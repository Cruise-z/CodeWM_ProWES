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

/// @brief Represents a pipe obstacle in the Flappy Bird game
class Pipe {
 public:
  /// @brief Default constructor
  Pipe();

  /// @brief Moves the pipe horizontally
  void move();

  /// @brief Generates a new pipe at a random height
  void generate();

  /// @brief Gets the current x position of the pipe
  /// @return x position as float
  float get_x_position() const;

  /// @brief Gets the current y position of the top pipe
  /// @return y position as float
  float get_top_pipe_y_position() const;

  /// @brief Gets the current y position of the bottom pipe
  /// @return y position as float
  float get_bottom_pipe_y_position() const;

  /// @brief Gets the width of the pipe
  /// @return width as float
  float get_width() const;

  /// @brief Checks if the pipe has passed the bird's x position
  /// @return true if pipe has passed bird, false otherwise
  bool has_passed_bird() const;

  /// @brief Resets the pipe's state
  void reset();

 private:
  /// @brief Current x position of the pipe
  float x_position_;

  /// @brief Current y position of the top pipe
  float top_pipe_y_position_;

  /// @brief Current y position of the bottom pipe
  float bottom_pipe_y_position_;

  /// @brief Width of the pipe
  float width_;

  /// @brief Flag indicating if the pipe has passed the bird
  bool has_passed_bird_;
};

#endif  // INCLUDE_PIPE_H_