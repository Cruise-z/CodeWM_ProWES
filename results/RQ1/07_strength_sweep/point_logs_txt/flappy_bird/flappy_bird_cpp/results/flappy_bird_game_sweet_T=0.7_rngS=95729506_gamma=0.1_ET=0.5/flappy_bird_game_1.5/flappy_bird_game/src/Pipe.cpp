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
    : x_position_(800.0f),
      y_top_(0.0f),
      y_bottom_(0.0f),
      passed_(false) {}

void Pipe::move() {
  x_position_ -= kSpeed;
}

void Pipe::generate() {
  // Generate random height for the top pipe
  // Note: In a real implementation, this would use a proper random number generator
  // For now, we'll use a simple deterministic approach for consistency
  y_top_ = static_cast<float>(rand() % 300 + 50);  // Random height between 50 and 350
  y_bottom_ = y_top_ + kGap;
  x_position_ = 800.0f;  // Reset x position to right edge
  passed_ = false;       // Reset passed flag
}