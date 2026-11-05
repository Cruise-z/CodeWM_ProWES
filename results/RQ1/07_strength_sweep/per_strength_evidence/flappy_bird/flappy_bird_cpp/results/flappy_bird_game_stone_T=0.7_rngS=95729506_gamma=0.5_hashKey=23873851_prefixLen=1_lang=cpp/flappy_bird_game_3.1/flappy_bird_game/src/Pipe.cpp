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
    : x_position_(800.0f),  // Start off-screen to the right
      y_top_(0.0f),
      y_bottom_(0.0f),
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
  // Generate a random vertical position for the gap
  const float gap_y = static_cast<float>(std::rand() % 300) + 100.0f;  // Between 100 and 400
  
  // Set top pipe position
  y_top_ = gap_y - kPipeGap;
  
  // Set bottom pipe position
  y_bottom_ = gap_y;
  
  // Reset passed flag
  passed_ = false;
}