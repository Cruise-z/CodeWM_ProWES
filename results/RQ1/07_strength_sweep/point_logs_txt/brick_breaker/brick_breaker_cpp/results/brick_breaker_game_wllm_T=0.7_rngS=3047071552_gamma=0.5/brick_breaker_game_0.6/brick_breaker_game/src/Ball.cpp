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
/// @brief Implementation of the Ball entity class.

#include "Ball.h"
#include <iostream>

/// @brief Default constructor for Ball.
/// Initializes the ball at position (0, 0) with zero velocity.
Ball::Ball() : x_(0), y_(0), vx_(0), vy_(0) {}

/// @brief Default destructor for Ball.
Ball::~Ball() {}

/// @brief Moves the ball according to its current velocity.
/// @return String indicating the result of the move operation.
std::string Ball::move() {
  x_ += vx_;
  y_ += vy_;
  return "Ball moved";
}

/// @brief Sets the position of the ball.
/// @param x The x-coordinate of the ball's position.
/// @param y The y-coordinate of the ball's position.
void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the current x-coordinate of the ball.
/// @return The x-coordinate of the ball.
int Ball::getX() const {
  return x_;
}

/// @brief Gets the current y-coordinate of the ball.
/// @return The y-coordinate of the ball.
int Ball::getY() const {
  return y_;
}