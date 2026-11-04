/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#ifndef INCLUDE_PIPE_H_
#define INCLUDE_PIPE_H_

/// @brief Pipe obstacle entity in the game
class Pipe {
 public:
  /// @brief Constructor initializes pipe properties
  Pipe();

  /// @brief Move the pipe horizontally towards the left
  void move();

  /// @brief Generate a new pipe at the right edge of the screen
  void generate();

 private:
  /// @brief X position of the pipe
  double x_position_;

  /// @brief Y position of the top pipe
  double top_pipe_y_;

  /// @brief Height of the top pipe
  double top_pipe_height_;

  /// @brief Y position of the bottom pipe
  double bottom_pipe_y_;

  /// @brief Height of the bottom pipe
  double bottom_pipe_height_;

  /// @brief Width of the pipe
  double width_;

  /// @brief Speed at which the pipe moves
  double speed_;
};

#endif  // INCLUDE_PIPE_H_