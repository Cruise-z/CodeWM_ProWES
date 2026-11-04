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

/// @brief Constructs a new Projectile instance at the specified position with velocity.
/// @param x Initial x-coordinate of the projectile.
/// @param y Initial y-coordinate of the projectile.
/// @param vx X-component of the projectile's velocity.
/// @param vy Y-component of the projectile's velocity.
Projectile::Projectile(float x, float y, float vx, float vy)
    : x_(x), y_(y), vx_(vx), vy_(vy) {}

/// @brief Updates the projectile's position based on its velocity.
void Projectile::move() {
  x_ += vx_;
  y_ += vy_;
}

/// @brief Checks if the projectile collides with a tank.
/// @param tank The tank to check collision against.
/// @return True if collision occurs, false otherwise.
bool Projectile::check_collision(const Tank& tank) const {
  const float tank_x = tank.get_x();
  const float tank_y = tank.get_y();
  
  // Simple point-in-point collision detection
  return (x_ == tank_x && y_ == tank_y);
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

/// @brief Gets the x-component of the projectile's velocity.
/// @return X-component of the velocity.
float Projectile::get_vx() const {
  return vx_;
}

/// @brief Gets the y-component of the projectile's velocity.
/// @return Y-component of the velocity.
float Projectile::get_vy() const {
  return vy_;
}