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

// Default constructor initializes pipe properties
Pipe::Pipe()
    : x_position_(800.0),     // Starting x position off-screen to the right
      top_pipe_y_(0.0),       // Top pipe y position
      bottom_pipe_y_(0.0),    // Bottom pipe y position
      width_(80.0),           // Pipe width
      gap_size_(200.0) {      // Gap between pipes
  // Seed random number generator
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  // Generate initial pipe positions
  generate();
}

// Move the pipe horizontally to the left
void Pipe::move() {
  // Move pipe leftward
  x_position_ -= 5.0;  // Adjust this value to control pipe speed
}

// Generate a new pipe at a random height
void Pipe::generate() {
  // Generate a random height for the gap (between 50 and 400)
  int gap_y = std::rand() % 350 + 50;
  
  // Set top pipe to end at the gap
  top_pipe_y_ = gap_y;
  
  // Set bottom pipe to start at the gap + gap size
  bottom_pipe_y_ = gap_y + gap_size_;
}