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

/// @file src/Tank.cpp
/// @brief Implementation of the Tank class that represents a tank entity in the game.

#include "Tank.h"

/// @brief Constructs a new Tank instance.
/// @details Initializes the tank at position (0, 0) facing north (0 degrees).
Tank::Tank() 
    : x_position_(0),
      y_position_(0),
      direction_(0) {}

/// @brief Moves the tank forward.
/// @details Updates the tank's position based on its current direction.
///          For simplicity, we assume movement of 10 units per move.
void Tank::move() {
  // Simplified movement logic - move 10 units in the current direction
  // Note: This is a basic implementation for the protocol test
  // In a full game, this would involve more complex physics
  const int32_t move_distance = 10;
  
  // Calculate new position based on direction (simplified trigonometry)
  // 0 degrees = North, 90 degrees = East, etc.
  // For this example, we'll just move in cardinal directions
  switch (direction_) {
    case 0:   // North
      y_position_ += move_distance;
      break;
    case 90:  // East
      x_position_ += move_distance;
      break;
    case 180: // South
      y_position_ -= move_distance;
      break;
    case 270: // West
      x_position_ -= move_distance;
      break;
    default:
      // For non-cardinal directions, we'll approximate
      // This is a simplification for the protocol test
      break;
  }
}

/// @brief Fires a projectile from the tank.
/// @details Creates and returns a projectile with the tank's current position and direction.
/// @return True if projectile was fired successfully, false otherwise.
/// @note In a more complete implementation, this would create a Projectile object
///       and potentially manage a collection of active projectiles.
bool Tank::fire() {
  // In a simplified implementation, we just return true
  // In a more complete version, this would create a Projectile object
  // and potentially manage projectile lifecycle
  return true;
}