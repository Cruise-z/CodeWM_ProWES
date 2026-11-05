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

/// @file src/Brick.cpp
/// @brief Implementation of the Brick entity class.

#include "Brick.h"

/// @brief Constructs a new Brick object with default position and state.
Brick::Brick() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(50.0f), 
      height_(20.0f),
      destroyed_(false) {}

/// @brief Destroys the Brick object.
Brick::~Brick() = default;

/// @brief Checks if the brick is destroyed.
/// @return True if the brick is destroyed, false otherwise.
bool Brick::isDestroyed() const {
  return destroyed_;
}

/// @brief Destroys the brick.
void Brick::destroy() {
  destroyed_ = true;
}

/// @brief Sets the position of the brick.
/// @param x The x coordinate of the brick's position.
/// @param y The y coordinate of the brick's position.
void Brick::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the current x position of the brick.
/// @return The x coordinate of the brick's position.
float Brick::getX() const {
  return x_;
}

/// @brief Gets the current y position of the brick.
/// @return The y coordinate of the brick's position.
float Brick::getY() const {
  return y_;
}

/// @brief Gets the width of the brick.
/// @return The width of the brick.
float Brick::getWidth() const {
  return width_;
}

/// @brief Gets the height of the brick.
/// @return The height of the brick.
float Brick::getHeight() const {
  return height_;
}