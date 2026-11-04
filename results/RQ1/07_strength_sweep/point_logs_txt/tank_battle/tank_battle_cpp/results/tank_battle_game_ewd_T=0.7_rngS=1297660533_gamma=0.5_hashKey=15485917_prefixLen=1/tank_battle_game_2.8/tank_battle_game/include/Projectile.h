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

#include "Tank.h"

/// @brief Represents a projectile entity in the game.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance at the specified position with velocity.
  /// @param x Initial x-coordinate of the projectile.
  /// @param y Initial y-coordinate of the projectile.
  /// @param vx X-component of the projectile's velocity.
  /// @param vy Y-component of the projectile's velocity.
  Projectile(float x = 0.0f, float y = 0.0f, float vx = 0.0f, float vy = 0.0f);

  /// @brief Updates the projectile's position based on its velocity.
  void move();

  /// @brief Checks if the projectile collides with a tank.
  /// @param tank The tank to check collision against.
  /// @return True if collision occurs, false otherwise.
  bool check_collision(const Tank& tank) const;

  /// @brief Gets the current x-coordinate of the projectile.
  /// @return X-coordinate of the projectile.
  float get_x() const;

  /// @brief Gets the current y-coordinate of the projectile.
  /// @return Y-coordinate of the projectile.
  float get_y() const;

  /// @brief Gets the x-component of the projectile's velocity.
  /// @return X-component of the velocity.
  float get_vx() const;

  /// @brief Gets the y-component of the projectile's velocity.
  /// @return Y-component of the velocity.
  float get_vy() const;

 private:
  /// @brief X-coordinate of the projectile's position.
  float x_;

  /// @brief Y-coordinate of the projectile's position.
  float y_;

  /// @brief X-component of the projectile's velocity.
  float vx_;

  /// @brief Y-component of the projectile's velocity.
  float vy_;
};

#endif  // INCLUDE_PROJECTILE_H_