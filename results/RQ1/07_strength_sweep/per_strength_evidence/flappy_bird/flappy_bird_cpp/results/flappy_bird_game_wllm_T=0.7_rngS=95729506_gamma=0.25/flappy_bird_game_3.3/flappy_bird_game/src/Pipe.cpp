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
#include <random>

Pipe::Pipe() 
    : x_(800.0f),           // Start off-screen to the right
      y_top_(0.0f),         // Initialize top pipe position
      y_bottom_(0.0f),      // Initialize bottom pipe position
      width_(50.0f),        // Default pipe width
      gap_(150.0f) {        // Default gap between pipes
  // Generate initial pipe positions
  generate();
}

void Pipe::move() {
  // Move pipe leftward
  x_ -= 2.0f;  // Adjust speed as needed
}

void Pipe::generate() {
  // Randomly generate the gap position
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(100, 400);
  
  // Generate a random y position for the top pipe
  int gap_y = dis(gen);
  
  // Calculate positions based on gap
  y_top_ = gap_y - gap_;
  y_bottom_ = gap_y;
  
  // Reset x position to right edge of screen
  x_ = 800.0f;
}