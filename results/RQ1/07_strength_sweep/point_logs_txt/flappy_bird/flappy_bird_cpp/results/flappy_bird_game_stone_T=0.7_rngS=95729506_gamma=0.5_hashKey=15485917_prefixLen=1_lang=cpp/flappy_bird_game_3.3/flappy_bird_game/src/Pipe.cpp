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
  // In a more complete implementation, this would set random y positions
  // For now, we'll just reset to initial position
  x_ = 800.0;
  // Note: In a real game, top_y_ and bottom_y_ would be set to random values
  // This is a simplified placeholder
}