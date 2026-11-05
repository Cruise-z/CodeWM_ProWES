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
/// @brief Interface for the Tank entity in the TankGame.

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

  /// @brief Moves the tank by the specified offset.
  /// @param dx Offset in x-direction.
  /// @param dy Offset in y-direction.
  void move(float dx, float dy);

  /// @brief Fires a projectile from the tank's current position.
  /// @return A new Projectile instance.
  Projectile fire();

  /// @brief Gets the current x-coordinate of the tank.
  /// @return X-coordinate of the tank.
  float get_x() const;

  /// @brief Gets the current y-coordinate of the tank.
  /// @return Y-coordinate of the tank.
  float get_y() const;

 private:
  /// @brief Current x-coordinate of the tank.
  float x_;

  /// @brief Current y-coordinate of the tank.
  float y_;
};

#endif  // INCLUDE_TANK_H_