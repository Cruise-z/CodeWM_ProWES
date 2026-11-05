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
/// @brief Implementation of the Projectile entity in the tank game.

#include "Projectile.h"

/// @brief Constructs a new Projectile instance
Projectile::Projectile() = default;

/// @brief Moves the projectile forward
void Projectile::move() {
  // Implementation for moving the projectile forward
  // In a more complex implementation, this might update position coordinates
}

/// @brief Checks for collisions with other entities
void Projectile::check_collision() {
  // Implementation for checking collisions
  // In a more complex implementation, this might check against tanks, walls, etc.
}