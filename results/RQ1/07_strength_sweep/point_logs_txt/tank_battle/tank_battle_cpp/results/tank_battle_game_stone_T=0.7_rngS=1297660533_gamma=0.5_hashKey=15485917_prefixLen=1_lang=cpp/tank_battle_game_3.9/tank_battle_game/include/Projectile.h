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

#include <cstdint>

/// @brief Represents a projectile entity in the game.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance.
  Projectile();

  /// @brief Moves the projectile forward.
  void move();

  /// @brief Checks for collision with a target.
  /// @param target_x X position of the target.
  /// @param target_y Y position of the target.
  /// @return True if collision occurred, false otherwise.
  bool check_collision(int32_t target_x, int32_t target_y);

 private:
  /// @brief The current x position of the projectile.
  int32_t x_position_;

  /// @brief The current y position of the projectile.
  int32_t y_position_;

  /// @brief The direction the projectile is moving (in degrees).
  int32_t direction_;

  /// @brief The speed of the projectile.
  int32_t speed_;
};

#endif  // INCLUDE_PROJECTILE_H_