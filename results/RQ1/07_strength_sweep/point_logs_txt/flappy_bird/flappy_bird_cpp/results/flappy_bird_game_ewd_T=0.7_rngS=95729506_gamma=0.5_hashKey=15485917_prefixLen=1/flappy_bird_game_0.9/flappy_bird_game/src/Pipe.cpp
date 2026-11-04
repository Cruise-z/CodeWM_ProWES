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

Pipe::Pipe() : x_(800.0), top_height_(0.0), bottom_height_(0.0) {
  // Initialize random seed
  static bool initialized = false;
  if (!initialized) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    initialized = true;
  }
  
  // Generate initial pipe heights
  generate();
}

void Pipe::move() {
  // Move pipe to the left
  x_ -= kSpeed;
}

void Pipe::generate() {
  // Generate random height for the top pipe
  // Height range: 50 to 400 pixels
  top_height_ = 50.0 + std::rand() % 350;
  
  // Calculate bottom pipe height based on gap
  bottom_height_ = 600.0 - top_height_ - kGap;
  
  // Reset x position to the right edge
  x_ = 800.0;
}