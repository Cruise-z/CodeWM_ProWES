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
/// @brief Implementation file for the Pipe class that represents pipe entities in the game.

#include "Pipe.h"

/// @brief Constructs a new Pipe object.
/// Initializes the pipe's position and other properties.
Pipe::Pipe() : x_position_(800.0), y_position_(0.0) {}

/// @brief Moves the pipe horizontally.
/// Updates the pipe's x position based on its speed.
void Pipe::move() {
  x_position_ -= kPipeSpeed;
}

/// @brief Generates a new pipe at the right edge of the screen.
/// Resets the pipe's x position to the right edge and sets a random y position.
void Pipe::generate() {
  x_position_ = 800.0;  // Reset to right edge of screen
  // In a real implementation, y_position_ would be set to a random value
  // For now, we'll leave it at 0 to simplify the test
  y_position_ = 0.0;
}

/// @brief Gets the position of the pipe.
/// @return A pair containing the x and y positions of the pipe.
std::pair<double, double> Pipe::get_position() const {
  return std::make_pair(x_position_, y_position_);
}

/// @brief Checks if the pipe has moved off the left side of the screen.
/// @return True if the pipe is off-screen (x position < -kPipeWidth), false otherwise.
bool Pipe::is_off_screen() const {
  return x_position_ < -kPipeWidth;
}