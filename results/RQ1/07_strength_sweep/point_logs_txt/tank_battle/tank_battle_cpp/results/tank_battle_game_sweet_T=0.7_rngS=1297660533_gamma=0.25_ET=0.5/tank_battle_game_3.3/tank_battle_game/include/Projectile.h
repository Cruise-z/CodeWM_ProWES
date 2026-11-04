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

#ifndef INCLUDE_PROJECTILE_H_
#define INCLUDE_PROJECTILE_H_

/// @brief Projectile entity in the game
class Projectile {
 public:
  /// @brief Constructor initializes projectile at given position
  /// @param x Initial x coordinate
  /// @param y Initial y coordinate
  Projectile(int x = 0, int y = 0);

  /// @brief Move the projectile forward
  void move();

  /// @brief Check if projectile has collided with something
  /// @return True if collision occurred, false otherwise
  bool check_collision() const;

  /// @brief Get the current x coordinate of the projectile
  /// @return X coordinate
  int get_x() const;

  /// @brief Get the current y coordinate of the projectile
  /// @return Y coordinate
  int get_y() const;

 private:
  /// @brief Current x coordinate of the projectile
  int x_;

  /// @brief Current y coordinate of the projectile
  int y_;
};

#endif  // INCLUDE_PROJECTILE_H_