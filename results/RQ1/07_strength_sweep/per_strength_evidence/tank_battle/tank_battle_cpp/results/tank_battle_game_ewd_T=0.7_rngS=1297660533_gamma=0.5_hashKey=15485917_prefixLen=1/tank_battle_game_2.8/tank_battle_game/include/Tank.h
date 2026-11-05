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

/// @brief Represents a tank entity in the game.
class Tank {
 public:
  /// @brief Constructs a new Tank instance at the specified position.
  /// @param x Initial x-coordinate of the tank.
  /// @param y Initial y-coordinate of the tank.
  Tank(float x = 0.0f, float y = 0.0f);

  /// @brief Moves the tank to a new position.
  /// @param x New x-coordinate.
  /// @param y New y-coordinate.
  void move(float x, float y);

  /// @brief Fires a projectile from the tank's current position.
  /// @param vx X-component of the projectile's velocity.
  /// @param vy Y-component of the projectile's velocity.
  /// @return A Projectile object fired from the tank.
  Projectile fire(float vx, float vy);

  /// @brief Gets the current x-coordinate of the tank.
  /// @return X-coordinate of the tank.
  float get_x() const;

  /// @brief Gets the current y-coordinate of the tank.
  /// @return Y-coordinate of the tank.
  float get_y() const;

 private:
  /// @brief X-coordinate of the tank's position.
  float x_;

  /// @brief Y-coordinate of the tank's position.
  float y_;
};

#endif  // INCLUDE_TANK_H_