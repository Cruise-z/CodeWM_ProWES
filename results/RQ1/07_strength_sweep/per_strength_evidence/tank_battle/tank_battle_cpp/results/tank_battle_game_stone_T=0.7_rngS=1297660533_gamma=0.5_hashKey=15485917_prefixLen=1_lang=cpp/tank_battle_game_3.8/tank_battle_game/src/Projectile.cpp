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
#include <cstdint>

/// @brief Constructs a new Projectile instance.
/// @details Initializes the projectile at position (0, 0) with direction 0 degrees.
Projectile::Projectile() : x_(0), y_(0), direction_(0) {}

/// @brief Constructs a Projectile instance with specified position and direction.
/// @param x The x-coordinate of the projectile's starting position.
/// @param y The y-coordinate of the projectile's starting position.
/// @param direction The direction the projectile is traveling (in degrees).
Projectile::Projectile(int32_t x, int32_t y, int32_t direction)
    : x_(x), y_(y), direction_(direction) {}

/// @brief Moves the projectile forward.
/// @details Updates the projectile's position based on its direction and speed.
void Projectile::move() {
  // In a more complete implementation, this would update the projectile's position
  // based on its direction and speed.
  // For now, we just simulate movement by updating coordinates.
  // Note: This is a simplified implementation for demonstration purposes.
  // In a real game, you would use trigonometric functions to calculate new positions.
  switch (direction_) {
    case 0:   // East
      x_ += kSpeed;
      break;
    case 90:  // North
      y_ -= kSpeed;
      break;
    case 180: // West
      x_ -= kSpeed;
      break;
    case 270: // South
      y_ += kSpeed;
      break;
    default:
      // For non-cardinal directions, we could use trigonometry
      // but for simplicity, we'll treat as moving east
      x_ += kSpeed;
      break;
  }
}

/// @brief Checks for collision with a target.
/// @param target_x X-coordinate of the target.
/// @param target_y Y-coordinate of the target.
/// @return True if collision occurred, false otherwise.
bool Projectile::check_collision(int32_t target_x, int32_t target_y) const {
  // Simple collision detection: check if projectile is at target position
  return (x_ == target_x && y_ == target_y);
}

/// @brief Gets the current x-coordinate of the projectile.
/// @return X-coordinate of the projectile.
int32_t Projectile::get_x() const {
  return x_;
}

/// @brief Gets the current y-coordinate of the projectile.
/// @return Y-coordinate of the projectile.
int32_t Projectile::get_y() const {
  return y_;
}