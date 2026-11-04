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
#include <cmath>

/// @brief Constructs a new Projectile instance at the origin.
Projectile::Projectile() : x_(0), y_(0), target_x_(0), target_y_(0) {}

/// @brief Constructs a new Projectile instance at a specified position heading towards a target.
/// @param start_x The x coordinate of the projectile's starting position.
/// @param start_y The y coordinate of the projectile's starting position.
/// @param target_x The x coordinate of the projectile's target.
/// @param target_y The y coordinate of the projectile's target.
Projectile::Projectile(int start_x, int start_y, int target_x, int target_y)
    : x_(start_x), y_(start_y), target_x_(target_x), target_y_(target_y) {}

/// @brief Moves the projectile according to its trajectory.
void Projectile::move() {
  // Calculate the distance to the target
  int dx = target_x_ - x_;
  int dy = target_y_ - y_;
  
  // Calculate the distance squared to avoid floating-point operations
  int distance_squared = dx * dx + dy * dy;
  
  // If we've reached or passed the target, stop moving
  if (distance_squared <= kSpeed * kSpeed) {
    x_ = target_x_;
    y_ = target_y_;
    return;
  }
  
  // Normalize direction vector and move by speed
  double distance = std::sqrt(distance_squared);
  x_ += static_cast<int>(kSpeed * dx / distance);
  y_ += static_cast<int>(kSpeed * dy / distance);
}

/// @brief Checks if the projectile collides with a given tank.
/// @param tank The tank to check collision against.
/// @return True if collision occurs, false otherwise.
bool Projectile::check_collision(const Tank& tank) const {
  // Get tank position
  auto tank_pos = tank.get_position();
  int tank_x = tank_pos.first;
  int tank_y = tank_pos.second;
  
  // Calculate distance squared between projectile and tank
  int dx = x_ - tank_x;
  int dy = y_ - tank_y;
  int distance_squared = dx * dx + dy * dy;
  
  // Collision occurs if distance is less than or equal to 1 unit (simple collision detection)
  // In a more complex game, this would likely be based on sprite dimensions
  return distance_squared <= 1;
}

/// @brief Gets the current position of the projectile.
/// @return A pair containing the x and y coordinates.
std::pair<int, int> Projectile::get_position() const {
  return std::make_pair(x_, y_);
}