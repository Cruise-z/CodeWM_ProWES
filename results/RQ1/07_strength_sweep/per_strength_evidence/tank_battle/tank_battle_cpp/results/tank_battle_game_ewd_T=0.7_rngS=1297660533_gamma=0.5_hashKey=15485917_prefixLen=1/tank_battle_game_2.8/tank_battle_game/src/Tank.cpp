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
/// @brief Implementation of the Tank class that represents a tank entity in the game.

#include "Tank.h"

/// @brief Constructs a new Tank instance at the specified position.
/// @param x Initial x-coordinate of the tank.
/// @param y Initial y-coordinate of the tank.
Tank::Tank(float x, float y) : x_(x), y_(y) {}

/// @brief Moves the tank to a new position.
/// @param x New x-coordinate.
/// @param y New y-coordinate.
void Tank::move(float x, float y) {
  x_ = x;
  y_ = y;
}

/// @brief Fires a projectile from the tank's current position.
/// @param vx X-component of the projectile's velocity.
/// @param vy Y-component of the projectile's velocity.
/// @return A Projectile object fired from the tank.
Projectile Tank::fire(float vx, float vy) {
  return Projectile(x_, y_, vx, vy);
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