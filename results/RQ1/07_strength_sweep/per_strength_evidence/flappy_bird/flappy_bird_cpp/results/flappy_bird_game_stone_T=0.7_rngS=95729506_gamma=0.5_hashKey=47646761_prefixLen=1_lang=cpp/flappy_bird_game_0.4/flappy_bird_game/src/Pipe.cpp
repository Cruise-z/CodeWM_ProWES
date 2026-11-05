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

// Default constructor
Pipe::Pipe()
    : x_(800.0),
      top_y_(0.0),
      bottom_y_(0.0),
      width_(50.0),
      speed_(3.0) {}

// Move the pipe
void Pipe::move() {
  // Move the pipe to the left
  x_ -= speed_;
}

// Generate a new pipe
void Pipe::generate() {
  // Reset the pipe position to the right side of the screen
  x_ = 800.0;
  
  // Randomly generate the gap position (between 100 and 400 pixels from the top)
  top_y_ = static_cast<double>(rand() % 300 + 100);
  
  // Calculate the bottom pipe's y position based on the gap
  bottom_y_ = top_y_ + 200;  // Gap size is 200 pixels
}