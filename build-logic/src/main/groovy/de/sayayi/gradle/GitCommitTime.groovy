/*
 * Copyright 2026 Jeroen Gremmen
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package de.sayayi.gradle

import org.gradle.api.GradleException
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.ValueSource
import org.gradle.api.provider.ValueSourceParameters
import org.gradle.process.ExecOperations

import javax.inject.Inject


/**
 * Provides the time of the last git commit in seconds since the epoch. If git is not installed, the working directory
 * is not part of a git repository or the repository has no commits, obtaining the value fails with a message asking
 * for the {@code SOURCE_DATE_EPOCH} environment variable.
 *
 * @author Jeroen Gremmen
 * @since 0.26.0
 */
abstract class GitCommitTime implements ValueSource<Long,Parameters>
{
  /**
   * Parameters of the git commit time value source.
   */
  interface Parameters extends ValueSourceParameters
  {
    /**
     * Returns the directory git is executed in.
     *
     * @return  git working directory
     */
    DirectoryProperty getWorkingDirectory()
  }


  /**
   * Returns the service used to execute git.
   *
   * @return  exec operations
   */
  @Inject
  abstract ExecOperations getExecOperations()


  @Override
  Long obtain()
  {
    def workingDir = parameters.workingDirectory.get().asFile
    def output = new ByteArrayOutputStream()

    def result

    try {
      result = execOperations.exec { spec ->
        spec.workingDir = workingDir
        spec.commandLine 'git', 'log', '-1', '--format=%ct'
        spec.standardOutput = output
        spec.errorOutput = OutputStream.nullOutputStream()
        spec.ignoreExitValue = true
      }
    } catch (GradleException ex) {
      // git could not be started
      throw noCommitTime(workingDir, ex)
    }

    def commitTime = output.toString().trim()
    if (result.exitValue != 0 || commitTime.isEmpty())
      throw noCommitTime(workingDir, null)

    return commitTime as long
  }


  private static GradleException noCommitTime(File workingDir, Throwable cause)
  {
    return new GradleException('Cannot determine the time of the last commit, as git is not available or ' +
        "${workingDir} is not a git repository with commits. Set the environment variable SOURCE_DATE_EPOCH " +
        '(seconds since the epoch) to build without git.', cause)
  }
}
