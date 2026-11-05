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
#include <cmath>

/// @brief Constructs a new Tank instance at the specified position.
/// @param x Initial x-coordinate of the tank.
/// @param y Initial y-coordinate of the tank.
Tank::Tank(float x, float y) : x_(x), y_(y) {}

/// @brief Moves the tank by the specified delta values.
/// @param dx Delta x-coordinate to move.
/// @param dy Delta y-coordinate to move.
void Tank::move(float dx, float dy) {
  x_ += dx;
  y_ += dy;
}

/// @brief Fires a projectile from the tank's current position.
/// @return Unique pointer to the newly fired projectile.
std::unique_ptr<Projectile> Tank::fire() {
  // Create a projectile with the tank's current position and some default velocity
  return std::make_unique<Projectile>(x_, y_, 1.0f, 0.0f);
}

/// @brief Gets the current x-coordinate of the tank.
/// @return X-coordinate of the tank.
float Tank::get_x() const {
  return x_;
}

/// @brief Gets the current y-coordinate of the tank.
/// @return Y-coordinate of the tank.
float Tank::get_y() const {
  return y_;
}