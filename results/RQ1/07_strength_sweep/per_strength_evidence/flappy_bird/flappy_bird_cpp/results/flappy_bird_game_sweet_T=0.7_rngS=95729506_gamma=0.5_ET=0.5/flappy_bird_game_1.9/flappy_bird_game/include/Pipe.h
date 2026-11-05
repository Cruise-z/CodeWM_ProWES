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

/// @file Pipe.h
/// @brief Interface for the pipe entity in the Flappy Bird game.

#ifndef INCLUDE_PIPE_H_
#define INCLUDE_PIPE_H_

/// @brief Class representing a pipe obstacle in the Flappy Bird game.
class Pipe {
 public:
  /// @brief Constructs a new Pipe instance.
  Pipe();

  /// @brief Moves the pipe horizontally towards the bird.
  void move();

  /// @brief Generates a new pipe at the right edge of the screen.
  void generate();

 private:
  /// @brief The x-coordinate of the pipe's position.
  int x_position_;

  /// @brief The y-coordinate of the top pipe's bottom edge.
  int top_pipe_bottom_;

  /// @brief The y-coordinate of the bottom pipe's top edge.
  int bottom_pipe_top_;

  /// @brief The width of the pipe.
  static constexpr int kPipeWidth = 50;

  /// @brief The gap between the top and bottom pipes.
  static constexpr int kPipeGap = 150;

  /// @brief The speed at which the pipe moves horizontally.
  static constexpr int kPipeSpeed = 3;
};

#endif  // INCLUDE_PIPE_H_