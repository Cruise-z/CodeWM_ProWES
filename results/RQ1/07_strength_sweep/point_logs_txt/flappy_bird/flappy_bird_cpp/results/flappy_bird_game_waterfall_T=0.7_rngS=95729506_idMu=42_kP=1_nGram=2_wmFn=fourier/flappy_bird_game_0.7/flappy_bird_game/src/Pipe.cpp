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

// Constructor initializes pipe properties
Pipe::Pipe()
    : x_(800.0),           // Start off-screen to the right
      top_height_(0.0),     // Will be set when generated
      bottom_y_(0.0),       // Will be calculated based on top_height_
      width_(50.0),         // Default pipe width
      speed_(3.0) {          // Default speed
  // Seed random number generator
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
}

// Move the pipe horizontally towards the left
void Pipe::move() {
  x_ -= speed_;
}

// Generate a new pipe at the right edge of the screen
void Pipe::generate() {
  // Reset x position to right edge
  x_ = 800.0;
  
  // Generate random height for top pipe (between 50 and 300)
  top_height_ = 50.0 + static_cast<double>(std::rand() % 251);
  
  // Calculate bottom pipe y position (leaving 150px gap between pipes)
  bottom_y_ = top_height_ + 150.0;
}