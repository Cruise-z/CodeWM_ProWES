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

#include <cstdint>

/// @brief Represents a projectile entity in the game.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance.
  Projectile();

  /// @brief Constructs a Projectile instance with specified position and direction.
  /// @param x The x-coordinate of the projectile's starting position.
  /// @param y The y-coordinate of the projectile's starting position.
  /// @param direction The direction the projectile is traveling (in degrees).
  Projectile(int32_t x, int32_t y, int32_t direction);

  /// @brief Moves the projectile forward.
  void move();

  /// @brief Checks for collision with a target.
  /// @param target_x X-coordinate of the target.
  /// @param target_y Y-coordinate of the target.
  /// @return True if collision occurred, false otherwise.
  bool check_collision(int32_t target_x, int32_t target_y) const;

  /// @brief Gets the current x-coordinate of the projectile.
  /// @return X-coordinate of the projectile.
  int32_t get_x() const;

  /// @brief Gets the current y-coordinate of the projectile.
  /// @return Y-coordinate of the projectile.
  int32_t get_y() const;

 private:
  /// @brief The x-coordinate of the projectile's position.
  int32_t x_;

  /// @brief The y-coordinate of the projectile's position.
  int32_t y_;

  /// @brief The direction the projectile is traveling (in degrees).
  int32_t direction_;

  /// @brief The speed of the projectile.
  static constexpr int32_t kSpeed = 5;
};

#endif  // INCLUDE_PROJECTILE_H_