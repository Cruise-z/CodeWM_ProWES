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
/// @brief Header file for the Projectile class.
/// This file declares the Projectile class which represents a projectile entity in the game.

#ifndef INCLUDE_PROJECTILE_H_
#define INCLUDE_PROJECTILE_H_

/// @brief Represents a projectile entity in the game.
/// This class encapsulates the behavior of a projectile, including movement and collision detection.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance.
  /// @param x The initial x-coordinate of the projectile.
  /// @param y The initial y-coordinate of the projectile.
  /// @param direction The direction the projectile is traveling (in degrees).
  Projectile(float x = 0.0f, float y = 0.0f, float direction = 0.0f);

  /// @brief Moves the projectile forward based on its current direction and speed.
  void move();

  /// @brief Checks if the projectile has collided with another object.
  /// @param other_x X-coordinate of the other object.
  /// @param other_y Y-coordinate of the other object.
  /// @param radius Radius of the other object for collision detection.
  /// @return True if a collision occurred, false otherwise.
  bool check_collision(float other_x, float other_y, float radius) const;

 private:
  /// @brief The x-coordinate of the projectile's position.
  float x_position_;

  /// @brief The y-coordinate of the projectile's position.
  float y_position_;

  /// @brief The direction the projectile is facing (in degrees).
  float direction_;

  /// @brief The speed of the projectile.
  static constexpr float kSpeed = 5.0f;
};

#endif  // INCLUDE_PROJECTILE_H_