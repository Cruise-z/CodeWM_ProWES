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

/// @brief Constructs a new Pipe instance.
/// @details Initializes the pipe's position to 0.
Pipe::Pipe() : position_(0) {}

/// @brief Moves the pipe horizontally.
/// @details Decreases the pipe's horizontal position by 5 units to simulate movement.
void Pipe::move() {
  position_ -= 5;
}

/// @brief Generates a new pipe at a random height.
/// @details Sets the pipe's position to a random value between 100 and 300.
void Pipe::generate() {
  // In a real implementation, this would generate a random height
  // For now, we'll just set it to a fixed value to demonstrate functionality
  position_ = 200;
}

/// @brief Gets the current horizontal position of the pipe.
/// @return The x-coordinate of the pipe's position.
int Pipe::getPosition() const {
  return position_;
}