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

  // Generate a new pipe at a random height
  void generate();

  // Get the x position of the pipe
  double get_x_position() const;

  // Get the top pipe height
  double get_top_height() const;

  // Get the bottom pipe height
  double get_bottom_height() const;

  // Check if the pipe has moved off the screen
  bool is_off_screen() const;

 private:
  // X position of the pipe
  double x_position_;

  // Height of the top pipe
  double top_height_;

  // Height of the bottom pipe
  double bottom_height_;

  // Width of the pipe
  static constexpr double kPipeWidth = 50.0;

  // Gap between top and bottom pipes
  static constexpr double kPipeGap = 150.0;

  // Speed at which the pipe moves
  static constexpr double kPipeSpeed = 2.0;
};

#endif  // INCLUDE_PIPE_H_