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

#include <utility>

/// @brief Represents a tank entity in the game.
class Tank {
 public:
  /// @brief Constructs a new Tank instance at the specified position.
  /// @param x Initial x-coordinate of the tank.
  /// @param y Initial y-coordinate of the tank.
  explicit Tank(int x = 0, int y = 0);

  /// @brief Moves the tank by the specified delta values.
  /// @param dx Delta x-coordinate to move.
  /// @param dy Delta y-coordinate to move.
  void move(int dx, int dy);

  /// @brief Fires a projectile from the tank's current position.
  /// @return A Projectile object representing the fired projectile.
  Projectile fire() const;

  /// @brief Gets the current x-coordinate of the tank.
  /// @return X-coordinate of the tank.
  int get_x() const;

  /// @brief Gets the current y-coordinate of the tank.
  /// @return Y-coordinate of the tank.
  int get_y() const;

 private:
  /// @brief The x-coordinate of the tank's position.
  int x_;

  /// @brief The y-coordinate of the tank's position.
  int y_;
};

#endif  // INCLUDE_TANK_H_