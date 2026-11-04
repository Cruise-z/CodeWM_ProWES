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

// Constructor implementation
Pipe::Pipe() 
    : x_(800.0),           // Start off-screen to the right
      top_y_(0.0),          // Initialize top pipe position
      bottom_y_(0.0),       // Initialize bottom pipe position
      width_(50.0),         // Default pipe width
      speed_(3.0) {         // Default pipe speed
  // Seed random number generator
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  generate();  // Generate initial pipe positions
}

// Destructor implementation
Pipe::~Pipe() = default;

// Move the pipe horizontally
void Pipe::move() {
  // Move pipe leftward
  x_ -= speed_;
}

// Generate a new pipe at a random height
void Pipe::generate() {
  // Generate a random height for the gap (between 150 and 400 pixels from top)
  const int gap_height = 150 + std::rand() % 251;  // 150 to 400 inclusive
  
  // Top pipe height is from top to the gap
  top_y_ = gap_height;
  
  // Bottom pipe starts at the bottom of the gap
  bottom_y_ = gap_height + 150;  // Gap size is 150 pixels
}