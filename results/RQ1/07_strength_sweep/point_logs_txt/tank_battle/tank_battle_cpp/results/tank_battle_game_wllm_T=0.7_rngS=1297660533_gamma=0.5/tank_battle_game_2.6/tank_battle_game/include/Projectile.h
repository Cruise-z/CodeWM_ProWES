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

/// @file include/Projectile.h
/// @brief Interface for the Projectile entity in the tank game.

#ifndef INCLUDE_PROJECTILE_H_
#define INCLUDE_PROJECTILE_H_

/// @brief Represents a projectile entity in the game.
/// This class encapsulates the behavior of a projectile including movement and collision detection.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance.
  Projectile();

  /// @brief Moves the projectile.
  /// This method handles the projectile's movement logic.
  void move();

  /// @brief Checks for collisions with other game entities.
  /// This method determines if the projectile has collided with something.
  void check_collision();
};

#endif  // INCLUDE_PROJECTILE_H_