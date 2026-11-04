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

/// @file include/Tank.h
/// @brief Header file for the Tank class.
/// This file declares the interface for the tank entity.

#ifndef INCLUDE_TANK_H_
#define INCLUDE_TANK_H_

/// @brief Tank entity class that handles tank movement and firing behavior.
class Tank {
 public:
  /// @brief Constructs a new Tank instance.
  Tank();

  /// @brief Moves the tank.
  void move();

  /// @brief Fires a projectile from the tank.
  void fire();
};

#endif  // INCLUDE_TANK_H_