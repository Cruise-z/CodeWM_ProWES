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

/// @brief Represents a projectile entity in the game
class Projectile {
 public:
  /// @brief Default constructor
  Projectile();

  /// @brief Constructor with initial position
  /// @param x initial x coordinate
  /// @param y initial y coordinate
  Projectile(int x, int y);

  /// @brief Move the projectile forward
  void move();

  /// @brief Check if the projectile collides with a target at given coordinates
  /// @param target_x x coordinate of target
  /// @param target_y y coordinate of target
  /// @return true if collision occurs, false otherwise
  bool check_collision(int target_x, int target_y) const;

  /// @brief Get the current position of the projectile
  /// @return position as a struct with x and y coordinates
  struct Position {
    int x = 0;
    int y = 0;
  } get_position() const;

 private:
  /// @brief Current position of the projectile
  Position position_;
};

#endif  // INCLUDE_PROJECTILE_H_