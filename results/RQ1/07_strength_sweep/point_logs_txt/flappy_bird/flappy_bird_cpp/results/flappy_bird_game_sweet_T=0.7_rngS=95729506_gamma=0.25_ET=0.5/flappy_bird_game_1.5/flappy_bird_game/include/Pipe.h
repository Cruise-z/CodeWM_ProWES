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
  // Constructor initializes the pipe
  Pipe();
  
  // Move the pipe horizontally
  void move();
  
  // Generate a new pipe at the specified x position
  void generate(double x_position);
  
  // Get the current x position of the pipe
  double get_x_position() const;
  
  // Get the current y position of the top pipe
  double get_top_y_position() const;
  
  // Get the height of the top pipe
  double get_top_height() const;
  
  // Get the height of the bottom pipe
  double get_bottom_height() const;
  
  // Check if the pipe has moved off the screen
  bool is_off_screen() const;
  
  // Check if the bird has passed the pipe
  bool has_been_passed() const;
  
  // Mark the pipe as passed
  void mark_as_passed();

 private:
  // Current x position of the pipe
  double x_position_;
  
  // Y position of the top pipe
  double top_y_position_;
  
  // Height of the top pipe
  double top_height_;
  
  // Height of the bottom pipe
  double bottom_height_;
  
  // Flag indicating if the pipe has been passed
  bool passed_;
  
  // Width of the pipe
  static constexpr double kPipeWidth = 50.0;
  
  // Gap between top and bottom pipes
  static constexpr double kPipeGap = 150.0;
  
  // Speed at which the pipe moves
  static constexpr double kPipeSpeed = 3.0;
  
  // Minimum height for pipes
  static constexpr double kMinPipeHeight = 50.0;
  
  // Maximum height for pipes
  static constexpr double kMaxPipeHeight = 300.0;
};

#endif  // INCLUDE_PIPE_H_