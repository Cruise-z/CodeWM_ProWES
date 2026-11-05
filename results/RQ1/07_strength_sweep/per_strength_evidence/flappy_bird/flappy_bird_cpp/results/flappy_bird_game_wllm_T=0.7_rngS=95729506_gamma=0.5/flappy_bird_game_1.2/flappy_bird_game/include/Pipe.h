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
/// @brief Interface for the pipe obstacle entities in the Flappy Bird game.

#ifndef INCLUDE_PIPE_H_
#define INCLUDE_PIPE_H_

#include <utility>

/// @brief Class representing a pipe obstacle in the Flappy Bird game.
class Pipe {
 public:
  /// @brief Constructs a new Pipe instance.
  Pipe();

  /// @brief Moves the pipe horizontally towards the bird.
  void move();

  /// @brief Generates a new pipe pair at the right edge of the screen.
  void generate();

 private:
  /// @brief Horizontal position of the pipe.
  double x_;

  /// @brief Vertical position of the top pipe.
  double top_height_;

  /// @brief Vertical position of the bottom pipe.
  double bottom_y_;

  /// @brief Width of the pipe.
  static constexpr double kWidth = 50.0;

  /// @brief Gap between top and bottom pipes.
  static constexpr double kGap = 150.0;

  /// @brief Speed at which pipes move leftward.
  static constexpr double kSpeed = 2.0;
};

#endif  // INCLUDE_PIPE_H_