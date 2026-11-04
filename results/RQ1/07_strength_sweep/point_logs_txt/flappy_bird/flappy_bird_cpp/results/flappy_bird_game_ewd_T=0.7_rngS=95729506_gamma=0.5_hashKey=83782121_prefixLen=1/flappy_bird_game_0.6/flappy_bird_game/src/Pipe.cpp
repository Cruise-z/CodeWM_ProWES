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

// Default constructor
Pipe::Pipe() 
    : x_(400.0),
      top_height_(0.0),
      bottom_height_(0.0),
      width_(50.0),
      speed_(3.0) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  // Generate initial pipe
  generate();
}

// Move the pipe horizontally
void Pipe::move() {
  x_ -= speed_;
}

// Generate a new pipe at a random height
void Pipe::generate() {
  // Generate a random height for the gap (between 100 and 300 pixels)
  const int gap_height = 150 + std::rand() % 150;
  
  // Generate a random position for the top pipe
  const int top_pipe_height = 50 + std::rand() % 300;
  
  // Calculate the bottom pipe height
  const int bottom_pipe_height = 600 - top_pipe_height - gap_height;
  
  // Set the heights
  top_height_ = static_cast<double>(top_pipe_height);
  bottom_height_ = static_cast<double>(bottom_pipe_height);
  
  // Reset x position to the right edge
  x_ = 400.0;
}