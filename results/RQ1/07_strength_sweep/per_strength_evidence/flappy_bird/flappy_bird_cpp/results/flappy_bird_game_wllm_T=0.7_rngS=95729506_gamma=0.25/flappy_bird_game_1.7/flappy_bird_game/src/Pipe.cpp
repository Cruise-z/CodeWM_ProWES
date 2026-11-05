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

// Constructor initializes pipe properties
Pipe::Pipe()
    : x_(800.0),      // Start off-screen to the right
      top_y_(0.0),     // Top pipe starts at the top
      bottom_y_(0.0),  // Bottom pipe starts at the bottom
      width_(50.0),    // Default pipe width
      speed_(3.0) {}   // Default pipe speed

// Move the pipe horizontally
void Pipe::move() {
  // Move pipe leftward (decrease x position)
  x_ -= speed_;
}

// Generate a new pipe at the right edge
void Pipe::generate() {
  // Reset x position to the right edge of the screen
  x_ = 800.0;
  
  // Randomly generate pipe heights (simplified for this example)
  // In a real game, these would be more sophisticated
  top_y_ = 100.0 + static_cast<double>(rand() % 200);
  bottom_y_ = top_y_ + 150.0;  // Leave gap for bird to pass through
}