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

Pipe::Pipe()
    : x_position_(800.0f),  // Start off-screen to the right
      top_height_(0.0f),
      bottom_height_(0.0f),
      has_bird_passed_(false) {
  generate();
}

void Pipe::move() {
  // Move the pipe leftward at a constant speed
  x_position_ -= kPipeSpeed;
}

void Pipe::generate() {
  // Reset the pipe's position to the right edge
  x_position_ = 800.0f;
  
  // Generate random heights for the top and bottom pipes
  // Ensure there's enough gap between them
  top_height_ = static_cast<float>(rand() % 200 + 50);  // Between 50 and 250
  bottom_height_ = 600.0f - top_height_ - kPipeGap;   // Fill remaining space minus gap
  
  // Reset the flag indicating if the bird has passed through
  has_bird_passed_ = false;
}

bool Pipe::is_off_screen() const {
  // Check if the pipe has moved completely off the left side of the screen
  return x_position_ + kPipeWidth < 0.0f;
}

bool Pipe::has_bird_passed() const {
  // Return whether the bird has passed through this pipe
  return has_bird_passed_;
}

float Pipe::get_x_position() const {
  return x_position_;
}

float Pipe::get_top_height() const {
  return top_height_;
}

float Pipe::get_bottom_height() const {
  return bottom_height_;
}