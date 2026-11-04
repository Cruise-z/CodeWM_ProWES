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

/// @brief Constructs a new Ball object with default position and velocity.
Ball::Ball() : x_(400), y_(300), dx_(2), dy_(2) {}

/// @brief Destroys the Ball object.
Ball::~Ball() = default;

/// @brief Moves the ball according to its current velocity.
void Ball::move() {
  x_ += dx_;
  y_ += dy_;
}

/// @brief Sets the position of the ball.
/// @param x X coordinate of the ball.
/// @param y Y coordinate of the ball.
void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the current X position of the ball.
/// @return X coordinate of the ball.
int Ball::getX() const {
  return x_;
}

/// @brief Gets the current Y position of the ball.
/// @return Y coordinate of the ball.
int Ball::getY() const {
  return y_;
}

/// @brief Sets the velocity of the ball.
/// @param dx Change in X position per move.
/// @param dy Change in Y position per move.
void Ball::setVelocity(int dx, int dy) {
  dx_ = dx;
  dy_ = dy;
}

/// @brief Gets the current X velocity of the ball.
/// @return X velocity of the ball.
int Ball::getDX() const {
  return dx_;
}

/// @brief Gets the current Y velocity of the ball.
/// @return Y velocity of the ball.
int Ball::getDY() const {
  return dy_;
}