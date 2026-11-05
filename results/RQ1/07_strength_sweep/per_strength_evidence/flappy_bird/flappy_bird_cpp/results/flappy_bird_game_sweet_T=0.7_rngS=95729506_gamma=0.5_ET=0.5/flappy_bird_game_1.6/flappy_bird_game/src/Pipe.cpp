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

/// @file Pipe.cpp
/// @brief Implementation of the pipe entity in the Flappy Bird game.

#include "Pipe.h"

/// @brief Constructs a new Pipe object with default position.
Pipe::Pipe() : x_position_(0) {}

/// @brief Moves the pipe to the left.
void Pipe::move() {
  x_position_ -= 5;  // Move left by 5 units
}

/// @brief Generates a new pipe at the right side of the screen.
void Pipe::generate() {
  x_position_ = 800;  // Reset to right side of screen (assuming 800px wide)
}

/// @brief Gets the current X position of the pipe.
/// @return The X position of the pipe.
int Pipe::getXPosition() const {
  return x_position_;
}