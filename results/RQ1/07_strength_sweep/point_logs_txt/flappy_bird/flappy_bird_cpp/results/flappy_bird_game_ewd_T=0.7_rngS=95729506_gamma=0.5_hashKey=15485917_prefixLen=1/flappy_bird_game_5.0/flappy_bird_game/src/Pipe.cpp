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

#include "Pipe.h"

// Default constructor
Pipe::Pipe() 
    : x_position_(0.0f), 
      y_position_(0.0f), 
      width_(50.0f) {}

// Move the pipe leftward
void Pipe::move() {
  // Move pipe leftward (decrease x position)
  x_position_ -= 2.0f;
}

// Generate a new pipe at the right edge
void Pipe::generate() {
  // Reset x position to the right edge of the screen
  x_position_ = 400.0f;  // Assuming screen width is 400 pixels
  
  // Generate a random y position for the gap (between 100 and 300)
  // Note: In a real implementation, this would use a proper random number generator
  y_position_ = 100.0f + static_cast<float>(rand() % 200);
}

// Get the current x position of the pipe
float Pipe::get_x_position() const {
  return x_position_;
}

// Get the current y position of the pipe
float Pipe::get_y_position() const {
  return y_position_;
}

// Get the width of the pipe
float Pipe::get_width() const {
  return width_;
}