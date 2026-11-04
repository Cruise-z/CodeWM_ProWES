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

/// @file src/Brick.cpp
/// @brief Implementation file for the Brick class that represents a brick in the Pong game.

#include "Brick.h"

/// @brief Constructs a new Brick object with default position.
Brick::Brick() : x_(360), y_(100), destroyed_(false) {}

/// @brief Sets the position of the brick.
/// @param x The x-coordinate of the brick's position.
/// @param y The y-coordinate of the brick's position.
void Brick::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the x-coordinate of the brick's position.
/// @return The x-coordinate of the brick's position.
int Brick::getX() const {
  return x_;
}

/// @brief Gets the y-coordinate of the brick's position.
/// @return The y-coordinate of the brick's position.
int Brick::getY() const {
  return y_;
}

/// @brief Checks if the brick is destroyed.
/// @return True if the brick is destroyed, false otherwise.
bool Brick::isDestroyed() const {
  return destroyed_;
}

/// @brief Destroys the brick.
/// @return A string indicating the result of the destroy operation.
std::string Brick::destroy() {
  destroyed_ = true;
  return "Brick destroyed successfully";
}