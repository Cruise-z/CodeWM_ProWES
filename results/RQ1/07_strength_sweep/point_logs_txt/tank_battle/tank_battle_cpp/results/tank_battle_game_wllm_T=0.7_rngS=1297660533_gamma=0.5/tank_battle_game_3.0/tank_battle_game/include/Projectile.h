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
/// @brief Header file for the Projectile class.
/// This file declares the interface for the projectile entity.

#ifndef INCLUDE_PROJECTILE_H_
#define INCLUDE_PROJECTILE_H_

/// @brief Projectile entity class that handles projectile movement and collision detection.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance.
  Projectile();

  /// @brief Moves the projectile.
  void move();

  /// @brief Checks for collisions with other entities.
  void check_collision();
};

#endif  // INCLUDE_PROJECTILE_H_