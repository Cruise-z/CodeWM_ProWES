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

/// @brief Constructs a new Projectile instance.
/// @details Initializes the projectile at position (0, 0) traveling north (0 degrees) at speed 5.
Projectile::Projectile() 
    : x_position_(0),
      y_position_(0),
      direction_(0),
      speed_(5) {}

/// @brief Moves the projectile in the game world.
/// @details Updates the projectile's position based on its direction and speed.
void Projectile::move() {
  // Move the projectile forward based on its direction and speed
  x_position_ += speed_ * 0.1;  // Simplified movement logic
  y_position_ += speed_ * 0.1;  // Simplified movement logic
}

/// @brief Checks for collision with other game entities.
/// @details Currently always returns false as no collision detection is implemented.
/// @return True if a collision occurred, false otherwise.
bool Projectile::check_collision() {
  // In a more complete implementation, this would check against other game entities
  // For now, we simply return false to indicate no collision
  return false;
}