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
    : x_position_(800.0f),  // Start pipe off-screen to the right
      top_height_(0.0f),
      bottom_height_(0.0f),
      has_bird_passed_(false) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  
  // Generate initial pipe heights
  generate();
}

void Pipe::move() {
  // Move the pipe leftward
  x_position_ -= kPipeSpeed;
}

void Pipe::generate() {
  // Generate random heights for the top and bottom pipes
  // Ensure there's enough gap between them
  const float min_height = 50.0f;
  const float max_height = 400.0f;
  
  // Generate a random height for the top pipe
  top_height_ = static_cast<float>(std::rand()) / RAND_MAX * (max_height - min_height) + min_height;
  
  // Calculate bottom pipe height to maintain gap
  bottom_height_ = 600.0f - top_height_ - kPipeGap;
  
  // Reset x position to the right edge
  x_position_ = 800.0f;
  
  // Reset bird pass flag
  has_bird_passed_ = false;
}

bool Pipe::is_off_screen() const {
  // Check if the pipe has moved off the left side of the screen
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