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

/// @brief Constructor initializes pipe at given position
/// @param x Initial X coordinate
/// @param y Initial Y coordinate
Pipe::Pipe(float x, float y) 
    : x_position_(x), 
      y_position_(y),
      velocity_(2.0f) {}

/// @brief Moves the pipe horizontally to the left
void Pipe::move() {
  x_position_ -= velocity_;
}

/// @brief Generates a new pipe at the specified position
/// @param x X coordinate for new pipe
/// @param y Y coordinate for new pipe
void Pipe::generate(float x, float y) {
  x_position_ = x;
  y_position_ = y;
}

/// @brief Gets the current X position of the pipe
/// @return Current X coordinate
float Pipe::GetX() const {
  return x_position_;
}

/// @brief Gets the current Y position of the pipe
/// @return Current Y coordinate
float Pipe::GetY() const {
  return y_position_;
}