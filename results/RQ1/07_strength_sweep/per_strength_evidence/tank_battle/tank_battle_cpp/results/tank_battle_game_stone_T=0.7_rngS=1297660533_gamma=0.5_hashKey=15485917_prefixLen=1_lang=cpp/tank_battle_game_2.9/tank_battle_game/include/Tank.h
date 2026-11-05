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

/// @brief Represents a tank entity in the game.
class Tank {
 public:
  /// @brief Constructs a new Tank instance at position (0, 0).
  Tank();

  /// @brief Constructs a new Tank instance at the specified position.
  /// @param x Initial x-coordinate.
  /// @param y Initial y-coordinate.
  Tank(int x, int y);

  /// @brief Moves the tank to a new position.
  /// @param x New x-coordinate.
  /// @param y New y-coordinate.
  void move(int x, int y);

  /// @brief Fires a projectile from the tank's current position.
  /// @return A new Projectile instance.
  class Projectile fire() const;

  /// @brief Gets the current x-coordinate of the tank.
  /// @return X-coordinate.
  int get_x() const;

  /// @brief Gets the current y-coordinate of the tank.
  /// @return Y-coordinate.
  int get_y() const;

 private:
  /// @brief The current x-coordinate of the tank.
  int x_;

  /// @brief The current y-coordinate of the tank.
  int y_;
};

#endif  // INCLUDE_TANK_H_