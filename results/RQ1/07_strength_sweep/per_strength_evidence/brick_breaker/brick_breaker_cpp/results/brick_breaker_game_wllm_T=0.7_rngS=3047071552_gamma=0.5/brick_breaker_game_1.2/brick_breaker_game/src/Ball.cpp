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

/// @file src/Ball.cpp
/// @brief Implementation file for the Ball class that represents the ball in the Pong game.

#include "Ball.h"

/// @brief Constructs a new Ball object with default position and velocity.
Ball::Ball() : x_(400), y_(300), velocity_x_(2), velocity_y_(2) {}

/// @brief Sets the position of the ball.
/// @param x The x-coordinate of the ball's position.
/// @param y The y-coordinate of the ball's position.
void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the x-coordinate of the ball's position.
/// @return The x-coordinate of the ball's position.
int Ball::getX() const {
  return x_;
}

/// @brief Gets the y-coordinate of the ball's position.
/// @return The y-coordinate of the ball's position.
int Ball::getY() const {
  return y_;
}

/// @brief Moves the ball according to its current velocity.
/// @return A string indicating the result of the move operation.
std::string Ball::move() {
  x_ += velocity_x_;
  y_ += velocity_y_;
  return "Ball moved successfully";
}