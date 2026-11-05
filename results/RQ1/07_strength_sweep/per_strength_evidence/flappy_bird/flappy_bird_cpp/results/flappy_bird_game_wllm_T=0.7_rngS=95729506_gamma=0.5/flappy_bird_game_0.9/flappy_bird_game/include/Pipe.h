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
/// @brief Header file for the Pipe class that represents pipe entities in the Flappy Bird game.

#ifndef INCLUDE_PIPE_H_
#define INCLUDE_PIPE_H_

#include <utility>

/// @brief Class representing pipe entities in the Flappy Bird game.
class Pipe {
 public:
  /// @brief Constructs a new Pipe object.
  Pipe();

  /// @brief Moves the pipe horizontally.
  void move();

  /// @brief Generates a new pipe at the right edge of the screen.
  void generate();

 private:
  /// @brief The horizontal position of the pipe.
  double x_position_;
  
  /// @brief The vertical position of the top pipe.
  double top_pipe_y_;
  
  /// @brief The vertical position of the bottom pipe.
  double bottom_pipe_y_;
  
  /// @brief The width of the pipe.
  static constexpr double kPipeWidth = 50.0;
  
  /// @brief The gap between the top and bottom pipes.
  static constexpr double kPipeGap = 150.0;
  
  /// @brief The speed at which pipes move from right to left.
  static constexpr double kPipeSpeed = 3.0;
};

#endif  // INCLUDE_PIPE_H_