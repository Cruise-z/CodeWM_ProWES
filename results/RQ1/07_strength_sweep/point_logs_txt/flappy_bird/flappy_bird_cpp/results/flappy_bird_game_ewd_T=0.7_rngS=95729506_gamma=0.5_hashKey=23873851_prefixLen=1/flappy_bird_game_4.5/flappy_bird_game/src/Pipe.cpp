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
    : x_(800.0f),        // Default starting position off-screen to the right
      top_height_(0.0f), // Default height
      bottom_height_(0.0f), // Default height
      speed_(3.0f) {      // Default movement speed
}

Pipe::~Pipe() = default;

void Pipe::move() {
  // Move the pipe leftward by subtracting speed from x position
  x_ -= speed_;
}

void Pipe::generate(float x, float top_height) {
  // Set the pipe's position and dimensions
  x_ = x;
  top_height_ = top_height;
  
  // Bottom height is calculated as the difference between screen height and top height
  // Assuming a fixed screen height for this example (you might want to pass this in)
  const float screen_height = 600.0f; 
  bottom_height_ = screen_height - top_height_;
}

float Pipe::GetX() const {
  return x_;
}

float Pipe::GetTopHeight() const {
  return top_height_;
}

float Pipe::GetBottomHeight() const {
  return bottom_height_;
}

bool Pipe::IsOffScreen() const {
  // Check if the pipe has moved completely off the left side of the screen
  return x_ < -100.0f; // Assuming pipe width is around 100px, adjust as needed
}