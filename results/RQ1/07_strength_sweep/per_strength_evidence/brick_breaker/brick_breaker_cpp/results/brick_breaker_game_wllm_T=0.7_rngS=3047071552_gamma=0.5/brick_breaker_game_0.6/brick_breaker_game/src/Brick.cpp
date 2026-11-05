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
#include <iostream>

/// @brief Default constructor for Brick.
/// Initializes the brick at position (0, 0) with default size and not destroyed.
Brick::Brick() 
    : x_(0), 
      y_(0), 
      width_(20), 
      height_(10), 
      destroyed_(false) {}

/// @brief Default destructor for Brick.
Brick::~Brick() {}

/// @brief Destroys the brick.
/// @return String indicating the result of the destroy operation.
std::string Brick::destroy() {
  destroyed_ = true;
  return "Brick destroyed";
}

/// @brief Sets the position of the brick.
/// @param x The x-coordinate of the brick's position.
/// @param y The y-coordinate of the brick's position.
void Brick::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Gets the current x-coordinate of the brick.
/// @return The x-coordinate of the brick.
int Brick::getX() const {
  return x_;
}

/// @brief Gets the current y-coordinate of the brick.
/// @return The y-coordinate of the brick.
int Brick::getY() const {
  return y_;
}

/// @brief Gets the width of the brick.
/// @return The width of the brick.
int Brick::getWidth() const {
  return width_;
}

/// @brief Gets the height of the brick.
/// @return The height of the brick.
int Brick::getHeight() const {
  return height_;
}

/// @brief Checks if the brick is destroyed.
/// @return True if the brick is destroyed, false otherwise.
bool Brick::isDestroyed() const {
  return destroyed_;
}