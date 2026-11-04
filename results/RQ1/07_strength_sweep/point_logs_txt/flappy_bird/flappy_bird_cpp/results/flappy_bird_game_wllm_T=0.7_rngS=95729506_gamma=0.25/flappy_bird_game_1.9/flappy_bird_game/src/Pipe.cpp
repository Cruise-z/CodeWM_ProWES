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

Pipe::Pipe() 
    : x_(800.0f),
      top_y_(0.0f),
      bottom_y_(0.0f),
      width_(50.0f),
      speed_(3.0f) {}

void Pipe::move() {
  // Move the pipe leftward at its speed
  x_ -= speed_;
}

void Pipe::generate() {
  // Reset pipe to right edge of screen
  x_ = 800.0f;
  
  // Randomly generate pipe heights (simplified for this implementation)
  // In a real game, these would be randomized within certain bounds
  top_y_ = 100.0f + static_cast<float>(rand() % 200);
  bottom_y_ = top_y_ + 150.0f;  // Gap between pipes is 150 pixels
}