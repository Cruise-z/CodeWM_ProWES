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
Pipe::Pipe() : position_(0) {}

/// @brief Moves the pipe horizontally.
void Pipe::move() {
  // For simplicity, we'll assume a fixed horizontal movement
  position_ -= 5;
}

/// @brief Generates a new pipe at a random height.
void Pipe::generate() {
  // For simplicity, we don't actually generate at a random height
  // but we could add that logic here if needed
  // For now, we just ensure the pipe is reset to a default position
  position_ = 400;  // Reset to right side of screen
}

/// @brief Gets the current x-coordinate position of the pipe.
/// @return The x-coordinate position of the pipe.
int Pipe::get_position() const {
  return position_;
}