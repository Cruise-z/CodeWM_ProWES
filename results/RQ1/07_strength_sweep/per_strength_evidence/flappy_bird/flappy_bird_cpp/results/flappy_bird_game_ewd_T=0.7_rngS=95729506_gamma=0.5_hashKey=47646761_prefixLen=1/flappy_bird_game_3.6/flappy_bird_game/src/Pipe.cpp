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

Pipe::Pipe(float x, float y) 
    : x_position_(x), 
      y_position_(y) {}

void Pipe::move() {
  // Move the pipe to the left by subtracting the speed
  x_position_ -= kSpeed;
}

void Pipe::generate(float x) {
  // Reset the pipe's x position to the specified value
  x_position_ = x;
  // Randomly set the y position within a valid range
  // For simplicity, we'll use a fixed value here
  // In a real implementation, this would be randomized
  y_position_ = 200.0f;
}

float Pipe::GetX() const {
  return x_position_;
}

float Pipe::GetY() const {
  return y_position_;
}