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
#include <iostream>

/// @brief Default constructor for Paddle.
/// Initializes the paddle at position (0, 0) with default size and zero velocity.
Paddle::Paddle() 
    : x_(0), 
      y_(0), 
      width_(10), 
      height_(50), 
      vx_(0), 
      vy_(0) {}

/// @brief Default destructor for Paddle.
Paddle::~Paddle() {}

/// @brief Moves the paddle according to its current velocity.
/// @return String indicating the result of the move operation.
std::string Paddle::move() {
  x_ += vx_;
  y_ += vy_;
  return "Paddle moved";
}

/// @brief Sets the position of the paddle.
/// @param x The x-coordinate of the paddle's position.
/// @param y The y-coordinate of the paddle's position.
void Paddle::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the current x-coordinate of the paddle.
/// @return The x-coordinate of the paddle.
int Paddle::getX() const {
  return x_;
}

/// @brief Gets the current y-coordinate of the paddle.
/// @return The y-coordinate of the paddle.
int Paddle::getY() const {
  return y_;
}

/// @brief Gets the width of the paddle.
/// @return The width of the paddle.
int Paddle::getWidth() const {
  return width_;
}

/// @brief Gets the height of the paddle.
/// @return The height of the paddle.
int Paddle::getHeight() const {
  return height_;
}