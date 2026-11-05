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

Pipe::Pipe() : x_(800.0f), top_height_(0.0f), bottom_height_(0.0f), passed_(false) {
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
  // Move pipe from right to left at a constant speed
  x_ -= 2.0f;  // Adjust this value to change pipe speed
}

void Pipe::generate() {
  // Reset the passed flag when generating a new pipe
  passed_ = false;
  
  // Generate random heights for top and bottom pipes
  // Ensure there's enough space for the bird to pass through
  const float min_height = 50.0f;
  const float max_height = 400.0f;
  const float gap_size = 150.0f;
  
  // Randomly generate top pipe height
  top_height_ = static_cast<float>(std::rand()) / RAND_MAX * (max_height - min_height) + min_height;
  
  // Calculate bottom pipe height based on top height and gap size
  bottom_height_ = 600.0f - top_height_ - gap_size;
  
  // Reset x position to right edge of screen
  x_ = 800.0f;
}