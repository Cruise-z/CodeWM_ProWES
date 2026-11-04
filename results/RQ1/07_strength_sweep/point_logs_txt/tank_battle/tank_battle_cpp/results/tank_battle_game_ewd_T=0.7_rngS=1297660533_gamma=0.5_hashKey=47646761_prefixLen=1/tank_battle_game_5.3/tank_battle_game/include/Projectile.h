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
  /// @brief Construct a new Projectile object
  Projectile();

  /// @brief Move the projectile
  void move();

  /// @brief Check for collision with a target
  /// @param target_x X coordinate of the target
  /// @param target_y Y coordinate of the target
  /// @return True if collision occurred, false otherwise
  bool check_collision(int target_x, int target_y);

 private:
  /// @brief The X position of the projectile
  int x_position_;
  
  /// @brief The Y position of the projectile
  int y_position_;
  
  /// @brief The X velocity of the projectile
  int x_velocity_;
  
  /// @brief The Y velocity of the projectile
  int y_velocity_;
};

#endif  // INCLUDE_PROJECTILE_H_