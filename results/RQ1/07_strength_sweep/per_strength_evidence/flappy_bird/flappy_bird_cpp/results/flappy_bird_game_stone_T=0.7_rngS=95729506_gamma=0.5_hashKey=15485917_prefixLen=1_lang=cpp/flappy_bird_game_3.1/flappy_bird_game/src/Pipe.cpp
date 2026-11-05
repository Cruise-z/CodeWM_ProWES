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

// Constructor implementation
Pipe::Pipe()
    : x_(800.0),
      top_y_(0.0),
      bottom_y_(0.0),
      width_(50.0),
      speed_(3.0) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move the pipe
void Pipe::move() {
  x_ -= speed_;
}

// Generate a new pipe
void Pipe::generate() {
  // Reset position to the right side of the screen
  x_ = 800.0;
  
  // Generate random height for the gap (between 150 and 400)
  // This is a simple approach - in a real game, you'd want more sophisticated
  // gap positioning to make the game challenging but fair
  const double gap_height = 150.0 + static_cast<double>(rand() % 250);
  
  // Top pipe height is from the top down to the gap
  top_y_ = gap_height;
  
  // Bottom pipe starts at the bottom and goes up to the gap height
  bottom_y_ = gap_height + 150.0;  // Gap between pipes is 150px
}