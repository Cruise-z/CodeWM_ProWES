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
/// @brief Interface for the Projectile entity in the TankGame.

#ifndef INCLUDE_PROJECTILE_H_
#define INCLUDE_PROJECTILE_H_

#include "Tank.h"

/// @brief Represents a projectile entity in the game.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance at the specified position.
  /// @param x Initial x-coordinate of the projectile.
  /// @param y Initial y-coordinate of the projectile.
  /// @param dx X-component of the projectile's velocity.
  /// @param dy Y-component of the projectile's velocity.
  Projectile(int x, int y, int dx, int dy);

  /// @brief Moves the projectile according to its velocity.
  void move();

  /// @brief Checks if the projectile collides with a tank.
  /// @param tank The tank to check collision against.
  /// @return True if collision occurs, false otherwise.
  bool check_collision(const Tank& tank) const;

  /// @brief Gets the current x-coordinate of the projectile.
  /// @return Current x-coordinate.
  int get_x() const;

  /// @brief Gets the current y-coordinate of the projectile.
  /// @return Current y-coordinate.
  int get_y() const;

 private:
  /// @brief The x-coordinate of the projectile.
  int x_;

  /// @brief The y-coordinate of the projectile.
  int y_;

  /// @brief The x-component of the projectile's velocity.
  int dx_;

  /// @brief The y-component of the projectile's velocity.
  int dy_;
};

#endif  // INCLUDE_PROJECTILE_H_