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

// Constructor initializes the pipe's position
Pipe::Pipe() : x_(800.0), top_height_(0.0), bottom_height_(0.0) {
  // Initialize random seed
  std::srand(static_cast<unsigned int>(std::time(nullptr)));
  
  // Generate initial pipe
  generate();
}

// Move the pipe horizontally
void Pipe::move() {
  // Move pipe left at constant speed
  x_ -= kSpeed;
}

// Generate a new pipe at the right edge
void Pipe::generate() {
  // Reset pipe position to the right edge
  x_ = 800.0;
  
  // Generate random height for the top pipe (between 50 and 350)
  top_height_ = static_cast<double>(std::rand() % 300 + 50);
  
  // Calculate bottom pipe height based on gap and top pipe height
  bottom_height_ = 600.0 - top_height_ - kGap;
}