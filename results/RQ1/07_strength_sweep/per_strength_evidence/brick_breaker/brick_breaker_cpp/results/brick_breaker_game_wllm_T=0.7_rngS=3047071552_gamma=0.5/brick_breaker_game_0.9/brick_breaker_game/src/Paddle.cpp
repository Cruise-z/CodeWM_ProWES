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
Paddle::Paddle()
    : x_(400.0f),
      y_(550.0f),
      dx_(0.0f) {}

/// @brief Destroys the Paddle object.
Paddle::~Paddle() = default;

/// @brief Moves the paddle according to its current velocity.
void Paddle::move() {
  x_ += dx_;
}

/// @brief Sets the position of the paddle.
/// @param x X coordinate of the paddle's position.
/// @param y Y coordinate of the paddle's position.
void Paddle::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

/// @brief Sets the velocity of the paddle.
/// @param dx Change in X position per frame.
void Paddle::setVelocity(float dx) {
  dx_ = dx;
}

/// @brief Gets the current X position of the paddle.
/// @return X coordinate of the paddle's position.
float Paddle::getX() const {
  return x_;
}

/// @brief Gets the current Y position of the paddle.
/// @return Y coordinate of the paddle's position.
float Paddle::getY() const {
  return y_;
}

/// @brief Gets the current X velocity of the paddle.
/// @return Change in X position per frame.
float Paddle::getDx() const {
  return dx_;
}