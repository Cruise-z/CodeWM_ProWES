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
/// @brief Implementation of the Tank entity in the TankGame.

#include "Tank.h"

/// @brief Constructs a new Tank instance at the origin.
Tank::Tank() : x_(0), y_(0) {}

/// @brief Moves the tank to a new position.
/// @param x The new x coordinate.
/// @param y The new y coordinate.
void Tank::move(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Fires a projectile from the tank.
/// @param target_x The x coordinate of the target.
/// @param target_y The y coordinate of the target.
/// @return A Projectile object representing the fired projectile.
Projectile Tank::fire(int target_x, int target_y) {
  // Create a projectile at the tank's current position heading towards the target
  Projectile projectile;
  // In a more complete implementation, we might want to set the projectile's
  // initial position to the tank's position, but since Projectile constructor
  // sets it to origin, we'll rely on the projectile being moved appropriately
  // by the caller or game engine.
  return projectile;
}

/// @brief Gets the current position of the tank.
/// @return A pair containing the x and y coordinates.
std::pair<int, int> Tank::get_position() const {
  return std::make_pair(x_, y_);
}