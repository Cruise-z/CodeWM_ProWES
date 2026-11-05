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
/// @brief Implementation of the Ball domain entity.

#include "Ball.h"

/// @brief Constructs a new Ball object with default position and velocity.
Ball::Ball() : x_(0), y_(0), dx_(0), dy_(0) {}

/// @brief Destroys the Ball object.
Ball::~Ball() = default;

/// @brief Moves the ball according to its current velocity.
void Ball::move() {
  x_ += dx_;
  y_ += dy_;
}

/// @brief Sets the position of the ball.
/// @param x The x coordinate of the ball's position.
/// @param y The y coordinate of the ball's position.
void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the current x position of the ball.
/// @return The x coordinate of the ball's position.
int Ball::getX() const {
  return x_;
}

/// @brief Gets the current y position of the ball.
/// @return The y coordinate of the ball's position.
int Ball::getY() const {
  return y_;
}

/// @brief Sets the velocity of the ball.
/// @param dx The change in x position per frame.
/// @param dy The change in y position per frame.
void Ball::setVelocity(int dx, int dy) {
  dx_ = dx;
  dy_ = dy;
}

/// @brief Gets the current x velocity of the ball.
/// @return The x velocity of the ball.
int Ball::getDX() const {
  return dx_;
}

/// @brief Gets the current y velocity of the ball.
/// @return The y velocity of the ball.
int Ball::getDY() const {
  return dy_;
}