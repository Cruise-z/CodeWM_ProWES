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
Ball::Ball() 
    : x_(0.0f), 
      y_(0.0f), 
      dx_(0.0f), 
      dy_(0.0f) {}

/// @brief Destroys the Ball object.
Ball::~Ball() = default;

/// @brief Moves the ball according to its current velocity.
void Ball::move() {
  x_ += dx_;
  y_ += dy_;
}

/// @brief Sets the position of the ball.
/// @param x The x-coordinate of the ball's position.
/// @param y The y-coordinate of the ball's position.
void Ball::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the x-coordinate of the ball's position.
/// @return The x-coordinate of the ball's position.
float Ball::getX() const {
  return x_;
}

/// @brief Gets the y-coordinate of the ball's position.
/// @return The y-coordinate of the ball's position.
float Ball::getY() const {
  return y_;
}

/// @brief Sets the velocity of the ball.
/// @param dx The change in x-coordinate per frame.
/// @param dy The change in y-coordinate per frame.
void Ball::setVelocity(float dx, float dy) {
  dx_ = dx;
  dy_ = dy;
}

/// @brief Gets the x-component of the ball's velocity.
/// @return The x-component of the ball's velocity.
float Ball::getDX() const {
  return dx_;
}

/// @brief Gets the y-component of the ball's velocity.
/// @return The y-component of the ball's velocity.
float Ball::getDY() const {
  return dy_;
}