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
/// @brief Implementation of the Paddle domain entity.

#include "Paddle.h"

/// @brief Constructs a new Paddle object with default position.
Paddle::Paddle() : x_(0), y_(0), dx_(0) {}

/// @brief Destroys the Paddle object.
Paddle::~Paddle() = default;

/// @brief Moves the paddle according to its current velocity.
void Paddle::move() {
  x_ += dx_;
}

/// @brief Sets the position of the paddle.
/// @param x The x coordinate of the paddle's position.
/// @param y The y coordinate of the paddle's position.
void Paddle::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the current x position of the paddle.
/// @return The x coordinate of the paddle's position.
int Paddle::getX() const {
  return x_;
}

/// @brief Gets the current y position of the paddle.
/// @return The y coordinate of the paddle's position.
int Paddle::getY() const {
  return y_;
}

/// @brief Sets the velocity of the paddle.
/// @param dx The change in x position per frame.
void Paddle::setVelocity(int dx) {
  dx_ = dx;
}

/// @brief Gets the current x velocity of the paddle.
/// @return The x velocity of the paddle.
int Paddle::getDX() const {
  return dx_;
}