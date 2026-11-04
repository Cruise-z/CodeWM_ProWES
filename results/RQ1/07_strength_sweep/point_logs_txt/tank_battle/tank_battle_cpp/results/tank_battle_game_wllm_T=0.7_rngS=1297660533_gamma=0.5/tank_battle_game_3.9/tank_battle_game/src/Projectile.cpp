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

/// @brief Constructs a new Projectile instance at the specified position with velocity.
/// @param x The initial x-coordinate of the projectile.
/// @param y The initial y-coordinate of the projectile.
/// @param dx The change in x per move.
/// @param dy The change in y per move.
Projectile::Projectile(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/// @brief Moves the projectile according to its velocity.
void Projectile::move() {
  x_ += dx_;
  y_ += dy_;
}

/// @brief Checks if the projectile collides with a target at the given coordinates.
/// @param target_x The x-coordinate of the target.
/// @param target_y The y-coordinate of the target.
/// @return True if collision detected, false otherwise.
bool Projectile::check_collision(int target_x, int target_y) const {
  return (x_ == target_x && y_ == target_y);
}

/// @brief Gets the current x-coordinate of the projectile.
/// @return The x-coordinate.
int Projectile::get_x() const {
  return x_;
}

/// @brief Gets the current y-coordinate of the projectile.
/// @return The y-coordinate.
int Projectile::get_y() const {
  return y_;
}