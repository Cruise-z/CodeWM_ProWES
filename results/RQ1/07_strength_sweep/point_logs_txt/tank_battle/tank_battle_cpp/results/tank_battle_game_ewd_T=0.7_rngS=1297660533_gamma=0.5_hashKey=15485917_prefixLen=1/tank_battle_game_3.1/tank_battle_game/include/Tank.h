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
/// @brief Interface for the Tank class that represents a tank entity in the game.

#ifndef INCLUDE_TANK_H_
#define INCLUDE_TANK_H_

#include "Projectile.h"

/// @class Tank
/// @brief Represents a tank entity in the game with movement and firing capabilities.
class Tank {
 public:
  /// @brief Constructs a new Tank instance at the specified position.
  /// @param x Initial x-coordinate of the tank.
  /// @param y Initial y-coordinate of the tank.
  Tank(float x = 0.0f, float y = 0.0f);

  /// @brief Moves the tank by the specified delta coordinates.
  /// @param dx Delta x-coordinate to move.
  /// @param dy Delta y-coordinate to move.
  void move(float dx, float dy);

  /// @brief Fires a projectile from the tank's current position.
  /// @return A Projectile object fired from the tank.
  Projectile fire();

  /// @brief Gets the current x-coordinate of the tank.
  /// @return X-coordinate of the tank.
  float get_x() const;

  /// @brief Gets the current y-coordinate of the tank.
  /// @return Y-coordinate of the tank.
  float get_y() const;

 private:
  /// @brief The x-coordinate of the tank's position.
  float x_;

  /// @brief The y-coordinate of the tank's position.
  float y_;
};

#endif  // INCLUDE_TANK_H_