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
#include <cstdint>

/// @brief Constructs a new Projectile instance.
/// @details Initializes the projectile at position (0, 0) moving east (90 degrees) with speed 5.
Projectile::Projectile() 
    : x_position_(0),
      y_position_(0),
      direction_(90),  // Start moving east
      speed_(5) {}

/// @brief Moves the projectile forward.
/// @details Updates the projectile's position based on its current direction and speed.
void Projectile::move() {
  // Simplified movement logic - move based on direction and speed
  // Note: This is a basic implementation for the protocol test
  // In a full game, this would involve more complex physics
  
  // Calculate new position based on direction and speed
  // 0 degrees = North, 90 degrees = East, etc.
  // For this example, we'll just move in cardinal directions
  switch (direction_) {
    case 0:   // North
      y_position_ += speed_;
      break;
    case 90:  // East
      x_position_ += speed_;
      break;
    case 180: // South
      y_position_ -= speed_;
      break;
    case 270: // West
      x_position_ -= speed_;
      break;
    default:
      // For non-cardinal directions, we'll approximate
      // This is a simplification for the protocol test
      break;
  }
}

/// @brief Checks for collision with a target.
/// @details Determines if the projectile has collided with a target at the given position.
/// @param target_x X position of the target.
/// @param target_y Y position of the target.
/// @return True if collision occurred, false otherwise.
bool Projectile::check_collision(int32_t target_x, int32_t target_y) {
  // Simplified collision detection - check if projectile position matches target position
  // In a more complete implementation, this would use distance calculation or bounding boxes
  return (x_position_ == target_x && y_position_ == target_y);
}