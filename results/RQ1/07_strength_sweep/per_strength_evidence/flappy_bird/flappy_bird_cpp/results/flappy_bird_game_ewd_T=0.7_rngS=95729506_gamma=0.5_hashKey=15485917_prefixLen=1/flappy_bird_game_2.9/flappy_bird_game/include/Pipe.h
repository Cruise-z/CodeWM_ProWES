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
  // Default constructor
  Pipe();

  // Move the pipe horizontally
  void move();

  // Generate a new pipe at a random height
  void generate();

  // Get the current x position of the pipe
  float get_x_position() const;

  // Get the current y position of the top pipe
  float get_top_pipe_y_position() const;

  // Get the current y position of the bottom pipe
  float get_bottom_pipe_y_position() const;

  // Get the width of the pipe
  float get_width() const;

  // Check if the pipe has moved off the screen
  bool is_off_screen() const;

  // Check if the bird has passed through the pipe
  bool has_been_passed() const;

  // Mark the pipe as passed
  void mark_as_passed();

 private:
  // X position of the pipe
  float x_position_;

  // Y position of the top pipe
  float top_pipe_y_position_;

  // Y position of the bottom pipe
  float bottom_pipe_y_position_;

  // Width of the pipe
  float width_;

  // Flag indicating if the pipe has been passed
  bool has_been_passed_;
};

#endif  // INCLUDE_PIPE_H_