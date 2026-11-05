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

/// @brief Moves the projectile according to its trajectory.
void Projectile::move() {
  // Calculate the distance to the target
  int dx = target_x_ - x_;
  int dy = target_y_ - y_;
  
  // Calculate the distance squared (avoiding sqrt for performance)
  int distance_squared = dx * dx + dy * dy;
  
  // If we're very close to the target, stop moving
  if (distance_squared <= kSpeed * kSpeed) {
    x_ = target_x_;
    y_ = target_y_;
    return;
  }
  
  // Normalize the direction vector
  double magnitude = std::sqrt(distance_squared);
  double normalized_dx = static_cast<double>(dx) / magnitude;
  double normalized_dy = static_cast<double>(dy) / magnitude;
  
  // Move by the speed amount in the direction of the target
  x_ += static_cast<int>(normalized_dx * kSpeed);
  y_ += static_cast<int>(normalized_dy * kSpeed);
}

/// @brief Checks if the projectile has collided with a tank.
/// @param tank The tank to check collision against.
/// @return True if collision occurred, false otherwise.
bool Projectile::check_collision(const Tank& tank) const {
  // Get the tank's position
  auto tank_pos = tank.get_position();
  int tank_x = tank_pos.first;
  int tank_y = tank_pos.second;
  
  // Simple collision detection: if projectile is at the same position as tank
  // (or within a small tolerance, which isn't specified in requirements)
  // Here we assume exact match for simplicity
  return (x_ == tank_x && y_ == tank_y);
}

/// @brief Gets the current position of the projectile.
/// @return A pair containing the x and y coordinates.
std::pair<int, int> Projectile::get_position() const {
  return std::make_pair(x_, y_);
}