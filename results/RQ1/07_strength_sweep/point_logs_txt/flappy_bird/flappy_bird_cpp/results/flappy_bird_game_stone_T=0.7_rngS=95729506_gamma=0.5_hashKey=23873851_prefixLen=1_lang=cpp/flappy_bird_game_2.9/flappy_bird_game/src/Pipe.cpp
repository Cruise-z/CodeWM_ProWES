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
      gap_position_(300.0f) { // Default gap position
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
}

void Pipe::move() {
  // Move the pipe leftward at a constant speed
  x_position_ -= kPipeSpeed_;
}

void Pipe::generate() {
  // Reset pipe to the right edge of the screen
  x_position_ = 800.0f;
  
  // Generate a random gap position between 100 and 500 pixels from the top
  gap_position_ = 100.0f + static_cast<float>(std::rand() % 401);
}