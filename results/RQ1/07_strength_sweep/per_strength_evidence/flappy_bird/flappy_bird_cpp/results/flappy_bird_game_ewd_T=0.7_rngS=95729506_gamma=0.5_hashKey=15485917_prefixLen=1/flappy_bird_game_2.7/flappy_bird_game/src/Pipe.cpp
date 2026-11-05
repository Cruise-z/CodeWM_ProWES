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
#include <cstdlib>
#include <ctime>

// Default constructor
Pipe::Pipe()
    : x_position_(800.0f),
      top_pipe_y_(0.0f),
      bottom_pipe_y_(0.0f),
      width_(kDefaultWidth_),
      speed_(kDefaultSpeed_),
      passed_(false) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  // Generate initial pipe
  generate();
}

// Move the pipe horizontally
void Pipe::move() {
  x_position_ -= speed_;
}

// Generate a new pipe at a random height
void Pipe::generate() {
  // Generate a random height for the top pipe
  float random_height = static_cast<float>(std::rand()) / RAND_MAX *
                        (kMaxPipeHeight_ - kMinPipeHeight_) + kMinPipeHeight_;
  
  top_pipe_y_ = random_height;
  bottom_pipe_y_ = top_pipe_y_ + kGap_;
  x_position_ = 800.0f;  // Reset x position to right edge
  passed_ = false;       // Reset passed status
}

// Get the current x position of the pipe
float Pipe::get_x_position() const {
  return x_position_;
}

// Get the current y position of the top pipe
float Pipe::get_top_pipe_y() const {
  return top_pipe_y_;
}

// Get the current y position of the bottom pipe
float Pipe::get_bottom_pipe_y() const {
  return bottom_pipe_y_;
}

// Get the width of the pipe
float Pipe::get_width() const {
  return width_;
}

// Check if the pipe has moved off the screen
bool Pipe::is_off_screen() const {
  return x_position_ + width_ < 0.0f;
}

// Check if the bird has passed the pipe
bool Pipe::has_been_passed() const {
  return passed_;
}

// Mark the pipe as passed
void Pipe::mark_as_passed() {
  passed_ = true;
}