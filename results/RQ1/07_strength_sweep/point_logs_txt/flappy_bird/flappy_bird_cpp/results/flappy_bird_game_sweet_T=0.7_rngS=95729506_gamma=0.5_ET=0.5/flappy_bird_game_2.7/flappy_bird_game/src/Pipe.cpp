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
/// Initial position is set to 800 (off-screen to the right).
Pipe::Pipe() : position_(800) {}

/// @brief Moves the pipe horizontally towards the left.
/// Movement decreases the pipe's position by 5 units.
void Pipe::move() {
  position_ -= 5;
}

/// @brief Generates a new pipe at the right side of the screen.
/// Resets the pipe position to 800 (off-screen to the right).
void Pipe::generate() {
  position_ = 800;
}

/// @brief Gets the current horizontal position of the pipe.
/// @return The x-coordinate of the pipe's position.
int Pipe::getPosition() const {
  return position_;
}