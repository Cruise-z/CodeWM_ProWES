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
#include <cmath>

/// @brief Constructs a new Projectile instance at the specified position.
/// @param x Initial x-coordinate of the projectile.
/// @param y Initial y-coordinate of the projectile.
/// @param dx Delta x-coordinate for projectile movement.
/// @param dy Delta y-coordinate for projectile movement.
Projectile::Projectile(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/// @brief Moves the projectile by its velocity.
void Projectile::move() {
  x_ += dx_;
  y_ += dy_;
}

/// @brief Checks if the projectile collides with a tank.
/// @param tank The tank to check collision against.
/// @return True if collision occurs, false otherwise.
bool Projectile::check_collision(const Tank& tank) const {
  const float tank_x = tank.get_x();
  const float tank_y = tank.get_y();
  
  // Simple distance-based collision detection
  const float dx = x_ - tank_x;
  const float dy = y_ - tank_y;
  const float distance_squared = dx * dx + dy * dy;
  
  // Assuming tank has a radius of 1.0f for collision detection
  const float collision_radius = 1.0f;
  const float collision_distance_squared = collision_radius * collision_radius;
  
  return distance_squared <= collision_distance_squared;
}

/// @brief Gets the current x-coordinate of the projectile.
/// @return X-coordinate of the projectile.
float Projectile::get_x() const {
  return x_;
}

/// @brief Gets the current y-coordinate of the projectile.
/// @return Y-coordinate of the projectile.
float Projectile::get_y() const {
  return y_;
}