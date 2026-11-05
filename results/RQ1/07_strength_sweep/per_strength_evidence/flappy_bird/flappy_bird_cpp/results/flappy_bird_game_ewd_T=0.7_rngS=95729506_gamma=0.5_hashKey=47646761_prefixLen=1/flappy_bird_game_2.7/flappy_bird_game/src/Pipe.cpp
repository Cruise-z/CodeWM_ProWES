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

Pipe::Pipe(float x_position, float y_position)
    : x_position_(x_position), y_position_(y_position) {}

void Pipe::move() {
  // Move the pipe to the left by subtracting the speed
  x_position_ -= kSpeed_;
}

void Pipe::generate(float x_position) {
  // Reset the pipe's x position to the specified value
  x_position_ = x_position;
  // For simplicity, we'll keep the y position unchanged
  // In a real implementation, this might be randomized
}

float Pipe::GetX() const {
  return x_position_;
}

float Pipe::GetY() const {
  return y_position_;
}