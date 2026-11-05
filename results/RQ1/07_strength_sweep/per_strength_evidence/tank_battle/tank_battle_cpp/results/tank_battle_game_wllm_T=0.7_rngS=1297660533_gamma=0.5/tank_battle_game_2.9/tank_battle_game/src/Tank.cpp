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
/// @brief Implementation file for the Tank class.

#include "Tank.h"

/// @brief Constructs a new Tank instance.
/// Initializes the tank at position (0, 0) facing direction 0.
Tank::Tank() 
    : x_position_(0.0f),
      y_position_(0.0f),
      direction_(0.0f) {}

/// @brief Moves the tank.
/// Updates the tank's position based on its movement logic.
/// For this implementation, we simply increase the x-position by 1 unit.
void Tank::move() {
  x_position_ += 1.0f;
}

/// @brief Makes the tank fire a projectile.
/// Creates a new projectile at the tank's current position and direction.
/// For this implementation, we assume the projectile is created at the tank's
/// current position and moves in the same direction as the tank.
void Tank::fire() {
  // In a full implementation, this would typically create a projectile object
  // and add it to a collection of active projectiles.
  // For this minimal implementation, we just note that the tank fired.
}