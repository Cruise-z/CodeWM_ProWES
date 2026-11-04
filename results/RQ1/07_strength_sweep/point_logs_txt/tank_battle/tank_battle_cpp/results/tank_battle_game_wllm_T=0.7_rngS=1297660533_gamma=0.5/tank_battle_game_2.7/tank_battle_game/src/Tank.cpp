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
/// This file contains the implementation of the Tank class which represents
/// a tank entity in the game.

#include "Tank.h"

/// @brief Constructs a new Tank instance.
/// Initializes the tank's position to (0, 0) and direction to 0 degrees.
Tank::Tank()
    : x_position_(0.0f),
      y_position_(0.0f),
      direction_(0.0f) {}

/// @brief Moves the tank.
/// Updates the tank's position based on its movement logic.
/// For this implementation, we simply increment the x position.
void Tank::move() {
  x_position_ += 1.0f;  // Simple movement logic for demonstration
}

/// @brief Makes the tank fire a projectile.
/// Creates a new projectile at the tank's current position.
/// For this implementation, we assume the projectile is created elsewhere
/// and this method just serves as a placeholder for the interface.
void Tank::fire() {
  // In a full implementation, this would create a new projectile
  // at the tank's current position and direction
  // For now, we just mark that the tank fired (this could be used for
  // tracking or triggering projectile creation in the GameEngine)
}