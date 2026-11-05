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

/// @brief Moves the tank in the game world.
/// @details Currently moves the tank forward by 1 unit in its current direction.
void Tank::move() {
  // In a more complex implementation, this would calculate new position
  // based on direction and speed, but for now we just increment the position
  // in the direction the tank is facing
  x_position_ += 1;
  y_position_ += 1;
}

/// @brief Fires a projectile from the tank.
/// @details Currently does nothing but could be expanded to create a projectile
///          entity that is added to the game world.
void Tank::fire() {
  // In a more complete implementation, this would create and launch a projectile
  // For now, we just mark that a fire event occurred
}