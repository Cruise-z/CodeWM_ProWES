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
/// This file declares the Tank class which represents a tank entity in the game.

#ifndef INCLUDE_TANK_H_
#define INCLUDE_TANK_H_

/// @brief Represents a tank entity in the game.
/// This class encapsulates the behavior of a tank, including movement and firing.
class Tank {
 public:
  /// @brief Constructs a new Tank instance.
  Tank();

  /// @brief Moves the tank.
  /// This method updates the tank's position based on its movement logic.
  void move();

  /// @brief Makes the tank fire a projectile.
  /// This method creates a new projectile at the tank's position.
  void fire();

 private:
  /// @brief The x-coordinate of the tank's position.
  float x_position_;

  /// @brief The y-coordinate of the tank's position.
  float y_position_;

  /// @brief The direction the tank is facing (in degrees).
  float direction_;
};

#endif  // INCLUDE_TANK_H_