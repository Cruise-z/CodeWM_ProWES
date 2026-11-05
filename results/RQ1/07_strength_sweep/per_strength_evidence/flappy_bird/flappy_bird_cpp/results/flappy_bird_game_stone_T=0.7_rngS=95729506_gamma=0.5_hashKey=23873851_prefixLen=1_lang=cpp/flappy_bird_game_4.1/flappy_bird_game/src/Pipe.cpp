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
    : x_position_(800.0f),
      y_top_(0.0f),
      y_bottom_(0.0f),
      pipe_width_(50.0f),
      pipe_gap_(150.0f),
      is_active_(false) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
}

void Pipe::move() {
  // Move pipe leftward at a constant speed
  x_position_ -= 2.0f;
  
  // Mark as inactive if moved off screen
  if (x_position_ < -pipe_width_) {
    is_active_ = false;
  }
}

void Pipe::generate() {
  // Reset pipe position to right edge of screen
  x_position_ = 800.0f;
  
  // Generate random vertical position for the gap
  // Ensure gap fits within screen bounds
  const float min_y = 50.0f;
  const float max_y = 400.0f;
  y_top_ = static_cast<float>(std::rand()) / RAND_MAX * (max_y - min_y) + min_y;
  
  // Calculate bottom pipe position based on top pipe and gap
  y_bottom_ = y_top_ + pipe_gap_;
  
  // Activate the pipe
  is_active_ = true;
}