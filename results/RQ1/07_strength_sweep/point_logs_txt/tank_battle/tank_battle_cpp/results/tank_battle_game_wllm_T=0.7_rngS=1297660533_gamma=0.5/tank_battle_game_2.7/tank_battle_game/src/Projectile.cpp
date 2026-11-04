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
/// @brief Implementation file for the Projectile class.
/// This file contains the implementation of the Projectile class which represents
/// a projectile entity in the game.

#include "Projectile.h"

/// @brief Constructs a new Projectile instance.
/// Initializes the projectile's position to (0, 0), velocity to (0, 0),
/// and sets it as inactive.
Projectile::Projectile()
    : x_position_(0.0f),
      y_position_(0.0f),
      velocity_x_(0.0f),
      velocity_y_(0.0f),
      active_(false) {}

/// @brief Moves the projectile.
/// Updates the projectile's position based on its movement logic.
void Projectile::move() {
  // Only move if the projectile is active
  if (active_) {
    x_position_ += velocity_x_;
    y_position_ += velocity_y_;
  }
}

/// @brief Checks for collisions with other entities.
/// Determines if the projectile has collided with any obstacles or targets.
/// For this implementation, we assume a simple collision detection where
/// the projectile is considered to have collided if it moves beyond a certain
/// boundary (e.g., off-screen).
/// @return True if a collision occurred, false otherwise.
bool Projectile::check_collision() {
  // Simple collision detection: if projectile is off-screen, consider it a hit
  // For a real game, this would be more sophisticated
  if (x_position_ < 0 || x_position_ > 1000 || y_position_ < 0 || y_position_ > 1000) {
    active_ = false;
    return true;
  }
  return false;
}