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

Pipe::Pipe() : x_(800.0f), y_(0.0f), width_(50.0f), gap_(150.0f) {}

void Pipe::move() {
  // Move pipe to the left to simulate scrolling
  x_ -= 2.0f;  // Adjust this value to control pipe speed
}

void Pipe::generate() {
  // Reset pipe position to the right side of the screen
  x_ = 800.0f;
  
  // Randomly generate a new gap position (between 50 and 350 pixels from top)
  // This is a simplified approach for demonstration purposes
  y_ = 50.0f + static_cast<float>(rand() % 300);
}