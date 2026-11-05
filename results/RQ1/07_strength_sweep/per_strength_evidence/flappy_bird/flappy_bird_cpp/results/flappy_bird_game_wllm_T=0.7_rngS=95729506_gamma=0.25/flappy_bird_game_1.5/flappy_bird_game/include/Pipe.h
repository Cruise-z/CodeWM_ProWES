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
  
  // Generate a new pipe at the right edge
  void generate();
  
  // Get the x position of the pipe
  double get_x_position() const;
  
  // Get the top pipe height
  double get_top_height() const;
  
  // Get the bottom pipe height
  double get_bottom_height() const;
  
  // Check if the pipe has moved off the screen
  bool is_off_screen() const;
  
  // Check if the bird has passed the pipe
  bool has_been_passed() const;
  
  // Mark the pipe as passed
  void mark_as_passed();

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
  
  // Horizontal speed of the pipe
  static constexpr double kPipeSpeed = 3.0;
  
  // Whether the pipe has been passed by the bird
  bool passed_;
};

#endif  // INCLUDE_PIPE_H_