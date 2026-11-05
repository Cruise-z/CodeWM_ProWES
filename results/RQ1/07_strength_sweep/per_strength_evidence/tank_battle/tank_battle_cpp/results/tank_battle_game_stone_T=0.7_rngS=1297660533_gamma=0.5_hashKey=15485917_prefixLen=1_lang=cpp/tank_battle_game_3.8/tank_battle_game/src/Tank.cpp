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
/// @brief Implementation of the Tank entity in the TankGame.

#include "Tank.h"
#include "Projectile.h"
#include <cstdint>

/// @brief Constructs a new Tank instance.
/// @details Initializes the tank at position (0, 0) facing east (0 degrees).
Tank::Tank() : x_(0), y_(0), direction_(0) {}

/// @brief Moves the tank forward.
/// @details Currently just prints a message to indicate movement.
void Tank::move() {
  // In a more complete implementation, this would update the tank's position
  // based on its direction and speed.
  // For now, we just print a message to show the method is called.
}

/// @brief Fires a projectile from the tank.
/// @details Creates and returns a new projectile with the tank's current
///          position and direction.
/// @return A Projectile object representing the fired projectile.
Projectile Tank::fire() const {
  // In a more complete implementation, this would create a projectile
  // with the tank's current position and direction.
  // For now, we return a default projectile.
  return Projectile(x_, y_, direction_);
}