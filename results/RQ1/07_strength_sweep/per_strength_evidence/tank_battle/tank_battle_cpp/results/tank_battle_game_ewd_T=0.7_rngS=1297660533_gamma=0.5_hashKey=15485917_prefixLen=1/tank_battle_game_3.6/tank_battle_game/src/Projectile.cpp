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
/// @brief Implementation of the Projectile class that represents a projectile entity in the game.

#include "Projectile.h"
#include <cmath>

/// @brief Constructs a new Projectile instance at the specified position with velocity.
/// @param x Initial x-coordinate of the projectile.
/// @param y Initial y-coordinate of the projectile.
/// @param dx Velocity in x-direction.
/// @param dy Velocity in y-direction.
Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/// @brief Moves the projectile according to its velocity.
void Projectile::move() {
  x_ += dx_;
  y_ += dy_;
}

/// @brief Checks if the projectile collides with a target.
/// @param target_x X-coordinate of the target.
/// @param target_y Y-coordinate of the target.
/// @param target_radius Radius of the target.
/// @return True if collision occurs, false otherwise.
bool Projectile::check_collision(int target_x, int target_y, int target_radius) const {
  // Calculate the distance between the projectile and the target
  int dx = x_ - target_x;
  int dy = y_ - target_y;
  double distance = std::sqrt(dx * dx + dy * dy);
  
  // Check if the distance is less than or equal to the target's radius
  return distance <= target_radius;
}

/// @brief Gets the current x-coordinate of the projectile.
/// @return X-coordinate of the projectile.
int Projectile::get_x() const {
  return x_;
}

/// @brief Gets the current y-coordinate of the projectile.
/// @return Y-coordinate of the projectile.
int Projectile::get_y() const {
  return y_;
}