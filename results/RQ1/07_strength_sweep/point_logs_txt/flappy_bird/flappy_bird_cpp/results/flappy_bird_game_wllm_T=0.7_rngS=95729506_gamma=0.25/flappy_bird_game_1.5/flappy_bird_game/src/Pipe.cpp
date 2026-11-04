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

Pipe::Pipe() 
    : x_position_(800.0),  // Start off-screen to the right
      top_height_(0.0),
      bottom_height_(0.0),
      passed_(false) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  generate();
}

void Pipe::move() {
  x_position_ -= kPipeSpeed;
}

void Pipe::generate() {
  // Generate random heights for the pipes
  // Ensure there's enough space for the bird to pass through
  const double min_height = 50.0;
  const double max_height = 400.0;
  const double available_space = 600.0 - kPipeGap - min_height * 2;
  
  top_height_ = min_height + static_cast<double>(std::rand()) / RAND_MAX * available_space;
  bottom_height_ = 600.0 - kPipeGap - top_height_;
  
  // Reset x position to the right edge
  x_position_ = 800.0;
  
  // Reset passed flag
  passed_ = false;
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
  return x_position_ + kPipeWidth < 0.0;
}

bool Pipe::has_been_passed() const {
  return passed_;
}

void Pipe::mark_as_passed() {
  passed_ = true;
}