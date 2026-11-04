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

// Constructor initializes pipe at starting position
Pipe::Pipe() 
    : x_position_(800.0f),  // Start off-screen to the right
      y_position_(0.0f) {
  // Seed random number generator
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  generate();
}

// Move the pipe leftward
void Pipe::move() {
  x_position_ -= kSpeed;
}

// Generate a new pipe at a random height
void Pipe::generate() {
  // Generate a random y position for the top pipe
  // Ensuring there's enough space for the gap
  y_position_ = static_cast<float>(std::rand() % 300 + 50);  // Random between 50 and 350
}

// Get the current x-position of the pipe
float Pipe::get_x_position() const {
  return x_position_;
}

// Get the current y-position of the pipe
float Pipe::get_y_position() const {
  return y_position_;
}

// Get the width of the pipe
float Pipe::get_width() const {
  return kWidth;
}

// Get the gap size of the pipe
float Pipe::get_gap_size() const {
  return kGapSize;
}