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
/// @brief Implementation of the Paddle entity class.

#include "Paddle.h"

/// @brief Constructs a new Paddle object with default position.
Paddle::Paddle() 
    : x_(350.0f), 
      y_(550.0f), 
      width_(100.0f), 
      height_(20.0f) {}

/// @brief Destroys the Paddle object.
Paddle::~Paddle() = default;

/// @brief Moves the paddle left or right.
/// @param direction Direction to move (-1 for left, 1 for right).
void Paddle::move(int direction) {
  // Simple movement logic - in a real implementation, this might consider
  // screen boundaries and speed limits
  if (direction == -1) {
    x_ -= 10.0f;  // Move left
  } else if (direction == 1) {
    x_ += 10.0f;  // Move right
  }
}

/// @brief Sets the position of the paddle.
/// @param x The x coordinate of the paddle's position.
/// @param y The y coordinate of the paddle's position.
void Paddle::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the current x position of the paddle.
/// @return The x coordinate of the paddle's position.
float Paddle::getX() const {
  return x_;
}

/// @brief Gets the current y position of the paddle.
/// @return The y coordinate of the paddle's position.
float Paddle::getY() const {
  return y_;
}

/// @brief Gets the width of the paddle.
/// @return The width of the paddle.
float Paddle::getWidth() const {
  return width_;
}

/// @brief Gets the height of the paddle.
/// @return The height of the paddle.
float Paddle::getHeight() const {
  return height_;
}