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
/// @brief Implementation of the Projectile entity in the TankGame.

#include "Projectile.h"

/// @brief Constructs a new Projectile instance at position (0, 0).
Projectile::Projectile() : x_(0), y_(0) {}

/// @brief Constructs a new Projectile instance at the specified position.
/// @param x Initial x-coordinate.
/// @param y Initial y-coordinate.
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

/// @brief Moves the projectile to a new position.
/// @param x New x-coordinate.
/// @param y New y-coordinate.
void Projectile::move(int x, int y) {
  x_ = x;
  y_ = y;
}

/// @brief Checks if this projectile collides with a target tank.
/// @param target The tank to check collision against.
/// @return True if collision occurs, false otherwise.
bool Projectile::check_collision(const class Tank& target) const {
  return (x_ == target.get_x() && y_ == target.get_y());
}

/// @brief Gets the current x-coordinate of the projectile.
/// @return X-coordinate.
int Projectile::get_x() const {
  return x_;
}

/// @brief Gets the current y-coordinate of the projectile.
/// @return Y-coordinate.
int Projectile::get_y() const {
  return y_;
}