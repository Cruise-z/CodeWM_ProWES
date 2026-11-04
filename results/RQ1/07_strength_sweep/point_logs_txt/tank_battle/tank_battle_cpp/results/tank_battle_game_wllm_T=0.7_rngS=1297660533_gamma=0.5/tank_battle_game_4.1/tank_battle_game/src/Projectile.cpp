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

/// @file src/Projectile.cpp
/// @brief Implementation of the Projectile entity in the tank game.

#include "Projectile.h"

/// @brief Constructs a new Projectile instance at position (0, 0).
Projectile::Projectile() : x_(0), y_(0) {}

/// @brief Constructs a new Projectile instance at the specified position.
/// @param x The initial x coordinate.
/// @param y The initial y coordinate.
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

/// @brief Moves the projectile to a new position.
/// @param x The new x coordinate.
/// @param y The new y coordinate.
void Projectile::move(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Checks for collision with another entity (placeholder implementation).
/// @return True if collision occurred, false otherwise.
bool Projectile::check_collision() const {
  // Placeholder implementation - in a real game this would check
  // against other entities like tanks, obstacles, etc.
  return false;
}

/// @brief Gets the current x coordinate of the projectile.
/// @return The x coordinate.
int Projectile::get_x() const {
  return x_;
}

/// @brief Gets the current y coordinate of the projectile.
/// @return The y coordinate.
int Projectile::get_y() const {
  return y_;
}