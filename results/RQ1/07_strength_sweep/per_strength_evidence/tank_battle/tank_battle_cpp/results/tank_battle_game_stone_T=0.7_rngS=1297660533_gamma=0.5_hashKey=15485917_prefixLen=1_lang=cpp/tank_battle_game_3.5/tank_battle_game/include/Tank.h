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

#include <cstdint>

/// @brief Represents a tank entity in the game.
class Tank {
 public:
  /// @brief Constructs a new Tank instance.
  Tank();

  /// @brief Moves the tank forward.
  void move();

  /// @brief Fires a projectile from the tank.
  /// @return A Projectile object representing the fired projectile.
  class Projectile fire() const;

 private:
  /// @brief The x-coordinate of the tank's position.
  int32_t x_;

  /// @brief The y-coordinate of the tank's position.
  int32_t y_;

  /// @brief The direction the tank is facing (in degrees).
  int32_t direction_;
};

#endif  // INCLUDE_TANK_H_