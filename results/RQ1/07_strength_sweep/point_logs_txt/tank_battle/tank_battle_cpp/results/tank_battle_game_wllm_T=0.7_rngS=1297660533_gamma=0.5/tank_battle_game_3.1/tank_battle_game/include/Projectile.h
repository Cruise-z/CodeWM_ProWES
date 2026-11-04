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
  /// @brief Constructs a new Projectile instance at position (0, 0) with velocity (0, 0).
  Projectile();

  /// @brief Constructs a new Projectile instance at the specified position with specified velocity.
  /// @param x The initial x coordinate.
  /// @param y The initial y coordinate.
  /// @param vel_x The x component of the velocity.
  /// @param vel_y The y component of the velocity.
  Projectile(int x, int y, int vel_x, int vel_y);

  /// @brief Moves the projectile according to its velocity.
  void move();

  /// @brief Checks if the projectile has collided with another entity.
  /// @return True if collision occurred, false otherwise.
  bool check_collision();

  /// @brief Gets the current x coordinate of the projectile.
  /// @return The x coordinate.
  int get_x() const;

  /// @brief Gets the current y coordinate of the projectile.
  /// @return The y coordinate.
  int get_y() const;

 private:
  /// @brief The x coordinate of the projectile.
  int x_;

  /// @brief The y coordinate of the projectile.
  int y_;

  /// @brief The x component of the velocity.
  int vel_x_;

  /// @brief The y component of the velocity.
  int vel_y_;
};

#endif  // INCLUDE_PROJECTILE_H_