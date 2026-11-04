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
/// @brief Interface for the Projectile class that represents a projectile entity in the game.

#ifndef INCLUDE_PROJECTILE_H_
#define INCLUDE_PROJECTILE_H_

#include <utility>

/// @brief Represents a projectile entity in the game.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance at the specified position with velocity.
  /// @param x Initial x-coordinate of the projectile.
  /// @param y Initial y-coordinate of the projectile.
  /// @param dx Velocity in x-direction.
  /// @param dy Velocity in y-direction.
  Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

  /// @brief Moves the projectile according to its velocity.
  void move();

  /// @brief Checks if the projectile collides with a target.
  /// @param target_x X-coordinate of the target.
  /// @param target_y Y-coordinate of the target.
  /// @param target_radius Radius of the target.
  /// @return True if collision occurs, false otherwise.
  bool check_collision(int target_x, int target_y, int target_radius) const;

  /// @brief Gets the current x-coordinate of the projectile.
  /// @return X-coordinate of the projectile.
  int get_x() const;

  /// @brief Gets the current y-coordinate of the projectile.
  /// @return Y-coordinate of the projectile.
  int get_y() const;

 private:
  /// @brief The x-coordinate of the projectile's position.
  int x_;

  /// @brief The y-coordinate of the projectile's position.
  int y_;

  /// @brief The velocity in x-direction.
  int dx_;

  /// @brief The velocity in y-direction.
  int dy_;
};

#endif  // INCLUDE_PROJECTILE_H_