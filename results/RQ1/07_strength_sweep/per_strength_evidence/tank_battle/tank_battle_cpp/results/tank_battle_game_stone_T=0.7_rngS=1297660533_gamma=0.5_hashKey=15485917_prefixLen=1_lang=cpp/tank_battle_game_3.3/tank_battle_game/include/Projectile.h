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

/// @brief Represents a projectile entity in the game.
class Projectile {
 public:
  /// @brief Constructs a new Projectile instance.
  Projectile();

  /// @brief Moves the projectile in the game world.
  void move();

  /// @brief Checks for collision with other game entities.
  /// @return True if a collision occurred, false otherwise.
  bool check_collision();

 private:
  /// @brief The current x position of the projectile.
  int x_position_;

  /// @brief The current y position of the projectile.
  int y_position_;

  /// @brief The direction the projectile is traveling (in degrees).
  int direction_;

  /// @brief The speed of the projectile.
  int speed_;
};

#endif  // INCLUDE_PROJECTILE_H_