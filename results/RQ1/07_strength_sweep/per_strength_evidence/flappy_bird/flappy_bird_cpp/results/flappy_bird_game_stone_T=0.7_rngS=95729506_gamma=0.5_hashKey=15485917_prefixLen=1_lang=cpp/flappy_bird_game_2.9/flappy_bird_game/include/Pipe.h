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
  
  // Move the pipe leftward
  void move();
  
  // Generate a new pipe at the right edge
  void generate();
  
  // Check if the pipe has moved off the screen
  bool is_off_screen() const;
  
  // Check if the bird has passed through the pipe
  bool has_bird_passed() const;
  
  // Get the x position of the pipe
  float get_x_position() const;
  
  // Get the top height of the pipe
  float get_top_height() const;
  
  // Get the bottom height of the pipe
  float get_bottom_height() const;

 private:
  // X position of the pipe
  float x_position_;
  
  // Height of the top pipe segment
  float top_height_;
  
  // Height of the bottom pipe segment
  float bottom_height_;
  
  // Width of the pipe
  static constexpr float kPipeWidth = 60.0f;
  
  // Gap between top and bottom pipes
  static constexpr float kPipeGap = 150.0f;
  
  // Speed at which pipes move leftward
  static constexpr float kPipeSpeed = 3.0f;
  
  // Whether the pipe has been passed by the bird
  bool has_bird_passed_;
};

#endif  // INCLUDE_PIPE_H_