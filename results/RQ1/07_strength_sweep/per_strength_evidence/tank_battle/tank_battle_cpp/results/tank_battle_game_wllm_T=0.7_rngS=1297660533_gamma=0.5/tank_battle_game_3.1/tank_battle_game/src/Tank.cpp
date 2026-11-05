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

/// @file src/Tank.cpp
/// @brief Implementation of the Tank entity in the tank game.

#include "Tank.h"

/// @brief Constructs a new Tank instance at position (0, 0).
Tank::Tank() : x_(0), y_(0) {}

/// @brief Constructs a new Tank instance at the specified position.
/// @param x The initial x coordinate.
/// @param y The initial y coordinate.
Tank::Tank(int x, int y) : x_(x), y_(y) {}

/// @brief Moves the tank to a new position.
/// @param x The new x coordinate.
/// @param y The new y coordinate.
void Tank::move(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Fires a projectile from the tank's current position.
/// @return A new Projectile instance.
Projectile Tank::fire() {
  return Projectile(x_, y_, 5, 5);
}

/// @brief Gets the current x coordinate of the tank.
/// @return The x coordinate.
int Tank::get_x() const {
  return x_;
}

/// @brief Gets the current y coordinate of the tank.
/// @return The y coordinate.
int Tank::get_y() const {
  return y_;
}