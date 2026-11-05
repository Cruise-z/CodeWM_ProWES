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
    : x_(400.0f),           // Default starting x position
      top_height_(150.0f),  // Default top pipe height
      bottom_height_(150.0f), // Default bottom pipe height
      off_screen_(false) {   // Not off screen initially
}

// Destructor
Pipe::~Pipe() = default;

// Move the pipe to the left
void Pipe::move() {
  // Move pipe left by 2 units per frame (adjust as needed)
  x_ -= 2.0f;
}

// Generate a new pipe at a given position
void Pipe::generate(float x, float top_height) {
  x_ = x;
  top_height_ = top_height;
  // Bottom height is calculated as remaining screen space minus top height
  bottom_height_ = 600.0f - top_height_ - 200.0f;  // Assuming gap of 200px
  off_screen_ = false;
}

// Get the current X position of the pipe
float Pipe::GetX() const {
  return x_;
}

// Get the top height of the pipe
float Pipe::GetTopHeight() const {
  return top_height_;
}

// Get the bottom height of the pipe
float Pipe::GetBottomHeight() const {
  return bottom_height_;
}

// Check if the pipe has moved off the screen
bool Pipe::IsOffScreen() const {
  return off_screen_ || x_ < -50.0f;  // Pipe is off screen if it moves past left edge
}