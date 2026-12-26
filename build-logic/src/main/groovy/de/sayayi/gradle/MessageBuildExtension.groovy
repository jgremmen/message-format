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


/**
 * Version information of a project, shared with the convention plugins and the project scripts. It is registered as
 * {@code messageBuild} by the {@code de.sayayi.message.base} plugin.
 *
 * @author Jeroen Gremmen
 * @since 0.26.0
 */
class MessageBuildExtension
{
  /** Whether the project version is a snapshot version. */
  private final boolean snapshot

  /** Project version without the snapshot suffix. */
  private final String releaseVersion


  /**
   * Creates the version information.
   *
   * @param  snapshot       {@code true} if the project version is a snapshot version
   * @param  releaseVersion the project version without the snapshot suffix
   */
  MessageBuildExtension(boolean snapshot, String releaseVersion)
  {
    this.snapshot = snapshot
    this.releaseVersion = releaseVersion
  }


  /**
   * Returns whether the project version is a snapshot version.
   *
   * @return  {@code true} if the version ends with {@code -SNAPSHOT}
   */
  boolean isSnapshot() {
    snapshot
  }


  /**
   * Returns the project version without the snapshot suffix.
   *
   * @return  release version, e.g. {@code 0.26.0}
   */
  String getReleaseVersion() {
    releaseVersion
  }
}
