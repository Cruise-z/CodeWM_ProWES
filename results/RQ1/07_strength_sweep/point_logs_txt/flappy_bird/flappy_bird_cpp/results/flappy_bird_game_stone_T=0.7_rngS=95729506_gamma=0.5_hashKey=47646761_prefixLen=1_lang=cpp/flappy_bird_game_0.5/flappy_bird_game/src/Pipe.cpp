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
  // Move pipe to the left
  x_position_ -= kSpeed;
}

void Pipe::generate() {
  // Generate a random height for the top pipe
  // Ensure there's enough space for the bird to pass through
  top_height_ = static_cast<double>(std::rand() % 300 + 50);
  
  // Calculate bottom pipe height based on gap and top pipe height
  bottom_height_ = top_height_ + kGap;
}