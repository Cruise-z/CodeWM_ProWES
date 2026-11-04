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

Pipe::Pipe() : x_position_(800.0), top_height_(0.0), bottom_height_(0.0) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  // Generate initial pipe
  generate();
}

void Pipe::move() {
  // Move the pipe to the left
  x_position_ -= kPipeSpeed;
}

void Pipe::generate() {
  // Generate a random height for the top pipe (between 50 and 350)
  top_height_ = 50.0 + static_cast<double>(std::rand() % 300);
  
  // Calculate bottom pipe height based on top height and gap
  bottom_height_ = 600.0 - top_height_ - kPipeGap;
  
  // Reset x position to the right side of the screen
  x_position_ = 800.0;
}

double Pipe::get_x_position() const {
  return x_position_;
}

double Pipe::get_top_height() const {
  return top_height_;
}

double Pipe::get_bottom_height() const {
  return bottom_height_;
}

bool Pipe::is_off_screen() const {
  // Check if the pipe has moved off the left side of the screen
  return x_position_ + kPipeWidth < 0.0;
}