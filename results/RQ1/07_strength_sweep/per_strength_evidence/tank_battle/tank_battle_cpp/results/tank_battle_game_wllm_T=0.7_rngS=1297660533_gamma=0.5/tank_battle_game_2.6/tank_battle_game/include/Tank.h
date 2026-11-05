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
/// @brief Interface for the Tank entity in the tank game.

#ifndef INCLUDE_TANK_H_
#define INCLUDE_TANK_H_

/// @brief Represents a tank entity in the game.
/// This class encapsulates the behavior of a tank including movement and firing.
class Tank {
 public:
  /// @brief Constructs a new Tank instance.
  Tank();

  /// @brief Moves the tank.
  /// This method handles the tank's movement logic.
  void move();

  /// @brief Fires a projectile from the tank.
  /// This method creates and launches a projectile.
  void fire();
};

#endif  // INCLUDE_TANK_H_