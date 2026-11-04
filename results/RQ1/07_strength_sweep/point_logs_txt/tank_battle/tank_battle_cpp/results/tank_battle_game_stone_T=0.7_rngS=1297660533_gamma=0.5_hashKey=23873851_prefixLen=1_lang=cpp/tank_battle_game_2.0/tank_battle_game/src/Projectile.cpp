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

#include "Projectile.h"

/// @brief Construct a new Projectile object at position (x, y)
/// @param x initial x coordinate
/// @param y initial y coordinate
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

/// @brief Move the projectile one unit forward in its current direction
void Projectile::move() {
  // For simplicity, projectiles move upward (positive y direction)
  y_++;
}

/// @brief Check if the projectile has collided with a target
/// @return true if collision occurred, false otherwise
bool Projectile::check_collision() const {
  // Simple collision detection - assume collision occurs at y = 10
  return y_ >= 10;
}

/// @brief Get the current x position of the projectile
/// @return x coordinate
int Projectile::get_x() const {
  return x_;
}

/// @brief Get the current y position of the projectile
/// @return y coordinate
int Projectile::get_y() const {
  return y_;
}