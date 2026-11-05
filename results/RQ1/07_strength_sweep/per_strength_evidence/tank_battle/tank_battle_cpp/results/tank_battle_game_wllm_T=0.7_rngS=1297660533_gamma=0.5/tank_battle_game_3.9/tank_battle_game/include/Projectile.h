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
/// @brief Interface for the Projectile entity in the tank game.

#ifndef INCLUDE_PROJECTILE_H_
#define INCLUDE_PROJECTILE_H_

/// @brief Represents a projectile entity in the game.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance at the specified position with velocity.
  /// @param x The initial x-coordinate of the projectile.
  /// @param y The initial y-coordinate of the projectile.
  /// @param dx The change in x per move.
  /// @param dy The change in y per move.
  Projectile(int x = 0, int y = 0, int dx = 1, int dy = 0);

  /// @brief Moves the projectile according to its velocity.
  void move();

  /// @brief Checks if the projectile collides with a target at the given coordinates.
  /// @param target_x The x-coordinate of the target.
  /// @param target_y The y-coordinate of the target.
  /// @return True if collision detected, false otherwise.
  bool check_collision(int target_x, int target_y) const;

  /// @brief Gets the current x-coordinate of the projectile.
  /// @return The x-coordinate.
  int get_x() const;

  /// @brief Gets the current y-coordinate of the projectile.
  /// @return The y-coordinate.
  int get_y() const;

 private:
  /// @brief The x-coordinate of the projectile.
  int x_;

  /// @brief The y-coordinate of the projectile.
  int y_;

  /// @brief The change in x per move.
  int dx_;

  /// @brief The change in y per move.
  int dy_;
};

#endif  // INCLUDE_PROJECTILE_H_