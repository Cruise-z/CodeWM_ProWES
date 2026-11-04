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

Pipe::Pipe() : x_(800.0f), top_y_(0.0f), bottom_y_(0.0f), width_(50.0f), speed_(3.0f) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  
  // Generate initial pipe positions
  generate();
}

void Pipe::move() {
  // Move the pipe leftward
  x_ -= speed_;
}

void Pipe::generate() {
  // Generate a random height for the gap (between 150 and 350 pixels)
  const int gap_height = 150 + std::rand() % 201;
  
  // Generate random vertical position for the top pipe
  const int top_pipe_height = 50 + std::rand() % (400 - gap_height);
  
  // Set the positions
  top_y_ = static_cast<float>(top_pipe_height);
  bottom_y_ = static_cast<float>(top_pipe_height + gap_height);
}