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
Brick::Brick() : x_(300), y_(100), destroyed_(false) {}

/// @brief Destroys the Brick object.
Brick::~Brick() = default;

/// @brief Marks the brick as destroyed.
void Brick::destroy() {
  destroyed_ = true;
}

/// @brief Checks if the brick is destroyed.
/// @return True if the brick is destroyed, false otherwise.
bool Brick::isDestroyed() const {
  return destroyed_;
}

/// @brief Sets the position of the brick.
/// @param x X coordinate of the brick.
/// @param y Y coordinate of the brick.
void Brick::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the current X position of the brick.
/// @return X coordinate of the brick.
int Brick::getX() const {
  return x_;
}

/// @brief Gets the current Y position of the brick.
/// @return Y coordinate of the brick.
int Brick::getY() const {
  return y_;
}

/// @brief Gets the width of the brick.
/// @return Width of the brick.
int Brick::getWidth() const {
  return kDefaultWidth;
}

/// @brief Gets the height of the brick.
/// @return Height of the brick.
int Brick::getHeight() const {
  return kDefaultHeight;
}