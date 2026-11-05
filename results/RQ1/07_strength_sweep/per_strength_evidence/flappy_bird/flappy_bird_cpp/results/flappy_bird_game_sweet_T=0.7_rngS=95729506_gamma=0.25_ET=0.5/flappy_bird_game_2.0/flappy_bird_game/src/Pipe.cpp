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

Pipe::Pipe() : x_(800.0), y_top_(0.0), y_bottom_(0.0), width_(50.0), gap_(200.0) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  
  // Generate initial pipe positions
  generate();
}

void Pipe::move() {
  // Move pipe to the left
  x_ -= 5.0;  // Adjust this value to control pipe speed
}

void Pipe::generate() {
  // Reset pipe to right edge of screen
  x_ = 800.0;
  
  // Generate random height for top pipe
  // Ensure there's enough space for the bird to pass through
  const int min_height = 50;
  const int max_height = 400;
  const int top_height = min_height + (std::rand() % (max_height - min_height + 1));
  
  // Set pipe dimensions
  y_top_ = top_height;
  y_bottom_ = top_height + gap_;
}