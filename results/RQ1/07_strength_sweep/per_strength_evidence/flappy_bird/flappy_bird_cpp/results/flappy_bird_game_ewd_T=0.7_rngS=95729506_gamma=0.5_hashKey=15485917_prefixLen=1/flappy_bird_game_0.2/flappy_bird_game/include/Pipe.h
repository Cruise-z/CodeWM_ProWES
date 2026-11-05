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

class Pipe {
 public:
  // Constructor initializes the pipe at a default position
  Pipe();

  // Move the pipe horizontally to the left
  void move();

  // Generate a new pipe at the right edge of the screen
  void generate();

  // Get the x position of the pipe
  double get_x_position() const;

  // Get the gap position of the pipe
  double get_gap_position() const;

  // Check if the pipe has moved off the screen
  bool is_off_screen() const;

 private:
  // X position of the pipe
  double x_position_;

  // Y position of the gap in the pipe
  double gap_position_;

  // Width of the pipe
  static constexpr double kPipeWidth = 50.0;

  // Gap size between top and bottom parts of the pipe
  static constexpr double kGapSize = 150.0;

  // Speed at which the pipe moves
  static constexpr double kPipeSpeed = 3.0;

  // Screen width (assumed to be 800 for this implementation)
  static constexpr double kScreenWidth = 800.0;
};

#endif  // INCLUDE_PIPE_H_