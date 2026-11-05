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
    : x_(800.0f),           // Start off-screen to the right
      y_top_(0.0f),         // Initialize to 0
      y_bottom_(0.0f),      // Initialize to 0
      width_(50.0f),        // Default pipe width
      gap_(150.0f) {         // Default gap between pipes
  // Seed the random number generator
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  generate();
}

void Pipe::move() {
  // Move the pipe leftward to create scrolling effect
  x_ -= 2.0f;  // Adjust speed as needed
}

void Pipe::generate() {
  // Generate a random height for the gap
  // Ensure the gap stays within screen bounds
  const float min_gap_y = 50.0f;
  const float max_gap_y = 400.0f;  // Assuming screen height is around 500 pixels
  const float gap_position = static_cast<float>(std::rand()) / RAND_MAX * (max_gap_y - min_gap_y) + min_gap_y;
  
  // Set the positions for top and bottom pipes
  y_top_ = gap_position;
  y_bottom_ = gap_position + gap_;
}