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

#include <utility>

/// @brief Represents a projectile entity in the game.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance at the origin.
  Projectile();

  /// @brief Moves the projectile according to its trajectory.
  void move();

  /// @brief Checks if the projectile has collided with a tank.
  /// @param tank The tank to check collision against.
  /// @return True if collision occurred, false otherwise.
  bool check_collision(const Tank& tank) const;

  /// @brief Gets the current position of the projectile.
  /// @return A pair containing the x and y coordinates.
  std::pair<int, int> get_position() const;

 private:
  /// @brief The current x coordinate of the projectile.
  int x_;

  /// @brief The current y coordinate of the projectile.
  int y_;

  /// @brief The target x coordinate the projectile is heading towards.
  int target_x_;

  /// @brief The target y coordinate the projectile is heading towards.
  int target_y_;

  /// @brief The speed of the projectile.
  static constexpr int kSpeed = 5;
};

#endif  // INCLUDE_PROJECTILE_H_