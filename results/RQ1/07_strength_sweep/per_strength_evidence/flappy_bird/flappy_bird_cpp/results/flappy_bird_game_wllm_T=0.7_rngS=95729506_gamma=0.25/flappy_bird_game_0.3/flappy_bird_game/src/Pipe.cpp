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
    : x_(800.0f),           // Start off-screen to the right
      y_top_(0.0f),         // Top pipe starts at the top
      y_bottom_(0.0f),      // Bottom pipe starts at the bottom
      width_(50.0f),        // Default pipe width
      gap_(150.0f) {        // Default gap between pipes
}

void Pipe::move() {
  // Move the pipe leftward at a constant speed
  x_ -= 2.0f;  // Adjust this value to change pipe speed
}

void Pipe::generate() {
  // Reset the pipe to the right edge of the screen
  x_ = 800.0f;
  
  // Generate random height for the top pipe
  // Assuming screen height is 600 pixels, leave some margin
  const float min_height = 50.0f;
  const float max_height = 450.0f;  // 600 - gap - min_height
  y_top_ = min_height + static_cast<float>(rand()) / RAND_MAX * (max_height - min_height);
  
  // Calculate bottom pipe position based on top pipe and gap
  y_bottom_ = y_top_ + gap_;
}