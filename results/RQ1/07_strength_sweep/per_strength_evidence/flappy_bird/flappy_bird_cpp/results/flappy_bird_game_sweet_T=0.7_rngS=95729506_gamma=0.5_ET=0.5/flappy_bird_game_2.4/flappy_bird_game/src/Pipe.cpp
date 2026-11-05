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
/// @brief Implementation of the Pipe class that represents pipe entities in the game.

#include "Pipe.h"

/// @brief Constructs a new Pipe object with default state.
Pipe::Pipe()
    : x_(0),
      top_y_(0),
      top_height_(0),
      bottom_y_(0),
      bottom_height_(0),
      passed_(false) {}

/// @brief Moves the pipe horizontally to simulate scrolling.
void Pipe::move() {
  x_ -= 1;  // Move leftward to simulate scrolling
}

/// @brief Generates a new pipe at the specified position.
/// @param x The x-coordinate where the pipe should be generated.
void Pipe::generate(int x) {
  x_ = x;
  // Generate random heights for top and bottom pipes
  // For simplicity, we'll use fixed values in this basic implementation
  top_height_ = 100;   // Fixed top pipe height
  bottom_height_ = 150; // Fixed bottom pipe height
  top_y_ = 0;
  bottom_y_ = top_height_ + 150;  // Gap between pipes is 150
  passed_ = false;
}

/// @brief Checks if the pipe has been passed by the bird.
/// @return True if the pipe has been passed, false otherwise.
bool Pipe::isPassed() const {
  return passed_;
}

/// @brief Gets the x-coordinate of the pipe.
/// @return The x-coordinate as an integer.
int Pipe::getX() const {
  return x_;
}

/// @brief Gets the y-coordinate of the top pipe.
/// @return The y-coordinate as an integer.
int Pipe::getTopY() const {
  return top_y_;
}

/// @brief Gets the height of the top pipe.
/// @return The height as an integer.
int Pipe::getTopHeight() const {
  return top_height_;
}

/// @brief Gets the y-coordinate of the bottom pipe.
/// @return The y-coordinate as an integer.
int Pipe::getBottomY() const {
  return bottom_y_;
}

/// @brief Gets the height of the bottom pipe.
/// @return The height as an integer.
int Pipe::getBottomHeight() const {
  return bottom_height_;
}