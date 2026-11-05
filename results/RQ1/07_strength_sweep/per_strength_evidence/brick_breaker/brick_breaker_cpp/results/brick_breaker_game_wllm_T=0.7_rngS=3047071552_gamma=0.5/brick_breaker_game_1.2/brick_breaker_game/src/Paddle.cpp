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

/// @file src/Paddle.cpp
/// @brief Implementation file for the Paddle class that represents the paddle in the Pong game.

#include "Paddle.h"

/// @brief Constructs a new Paddle object with default position.
Paddle::Paddle() : x_(350), y_(550) {}

/// @brief Sets the position of the paddle.
/// @param x The x-coordinate of the paddle's position.
/// @param y The y-coordinate of the paddle's position.
void Paddle::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the x-coordinate of the paddle's position.
/// @return The x-coordinate of the paddle's position.
int Paddle::getX() const {
  return x_;
}

/// @brief Gets the y-coordinate of the paddle's position.
/// @return The y-coordinate of the paddle's position.
int Paddle::getY() const {
  return y_;
}

/// @brief Moves the paddle left.
/// @return A string indicating the result of the move operation.
std::string Paddle::moveLeft() {
  x_ -= 10;
  return "Paddle moved left successfully";
}

/// @brief Moves the paddle right.
/// @return A string indicating the result of the move operation.
std::string Paddle::moveRight() {
  x_ += 10;
  return "Paddle moved right successfully";
}