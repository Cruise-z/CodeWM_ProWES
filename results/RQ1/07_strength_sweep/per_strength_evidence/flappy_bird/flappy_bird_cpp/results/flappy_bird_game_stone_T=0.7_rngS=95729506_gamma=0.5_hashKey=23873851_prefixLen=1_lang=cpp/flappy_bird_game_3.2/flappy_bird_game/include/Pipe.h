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

#include <utility>

/// @brief Pipe obstacle in the game
class Pipe {
 public:
  /// @brief Default constructor
  Pipe();

  /// @brief Move the pipe horizontally
  void move();

  /// @brief Generate a new pipe at a given position
  /// @param position_x The x-coordinate where the pipe should be generated
  void generate(double position_x);

  /// @brief Get the current position of the pipe
  /// @return A pair containing the x and y coordinates of the pipe
  std::pair<double, double> get_position() const;

  /// @brief Check if the pipe has moved off-screen
  /// @return true if the pipe is off-screen, false otherwise
  bool is_off_screen() const;

  /// @brief Check if the bird has passed the pipe
  /// @param bird_x The x-coordinate of the bird
  /// @return true if the bird has passed the pipe, false otherwise
  bool has_bird_passed(double bird_x) const;

 private:
  /// @brief Current x-coordinate of the pipe
  double position_x_;

  /// @brief Current y-coordinate of the pipe
  double position_y_;

  /// @brief Width of the pipe
  static constexpr double kWidth = 50.0;

  /// @brief Height of the pipe
  static constexpr double kHeight = 300.0;

  /// @brief Speed at which the pipe moves horizontally
  static constexpr double kSpeed = 2.0;

  /// @brief Flag indicating if the pipe is active (on screen)
  bool is_active_;
};

#endif  // INCLUDE_PIPE_H_