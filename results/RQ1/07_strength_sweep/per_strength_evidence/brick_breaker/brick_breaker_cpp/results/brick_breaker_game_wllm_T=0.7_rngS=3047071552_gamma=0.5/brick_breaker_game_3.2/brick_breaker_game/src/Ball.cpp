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

#include "Ball.h"

/// @brief Constructs a new Ball instance with default position and velocity
Ball::Ball() : position_({0, 0}), velocity_({0, 0}) {}

/// @brief Moves the ball according to its current velocity
void Ball::move() {
  position_.first += velocity_.first;
  position_.second += velocity_.second;
}

/// @brief Sets the position of the ball
/// @param position New position as (x, y) pair
void Ball::setPosition(std::pair<int, int> position) {
  position_ = position;
}

/// @brief Gets the current position of the ball
/// @return Position as (x, y) pair
std::pair<int, int> Ball::getPosition() const {
  return position_;
}

/// @brief Sets the velocity of the ball
/// @param velocity New velocity as (dx, dy) pair
void Ball::setVelocity(std::pair<int, int> velocity) {
  velocity_ = velocity;
}

/// @brief Gets the current velocity of the ball
/// @return Velocity as (dx, dy) pair
std::pair<int, int> Ball::getVelocity() const {
  return velocity_;
}