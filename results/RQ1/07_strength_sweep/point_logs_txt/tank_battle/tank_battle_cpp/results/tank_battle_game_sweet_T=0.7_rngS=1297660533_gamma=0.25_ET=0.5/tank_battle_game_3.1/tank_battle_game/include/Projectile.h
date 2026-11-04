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

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior and state of a projectile,
 * including its position and movement capabilities.
 */
class Projectile {
 public:
  /**
   * @brief Construct a new Projectile object
   * 
   * Initializes the projectile at position (0, 0).
   */
  Projectile();

  /**
   * @brief Construct a new Projectile object at a specified position
   * 
   * @param x Initial x coordinate
   * @param y Initial y coordinate
   */
  Projectile(int x, int y);

  /**
   * @brief Move the projectile to a new position
   * 
   * @param x New x coordinate
   * @param y New y coordinate
   */
  void move(int x, int y);

  /**
   * @brief Check if the projectile collides with a given point
   * 
   * @param x X coordinate of the point to check
   * @param y Y coordinate of the point to check
   * @return true If the projectile collides with the point
   * @return false If the projectile does not collide with the point
   */
  bool check_collision(int x, int y) const;

  /**
   * @brief Get the current x position of the projectile
   * 
   * @return int The x coordinate
   */
  int get_x_position() const;

  /**
   * @brief Get the current y position of the projectile
   * 
   * @return int The y coordinate
   */
  int get_y_position() const;

 private:
  int x_position_;  ///< Current x coordinate of the projectile
  int y_position_;  ///< Current y coordinate of the projectile
};

#endif  // INCLUDE_PROJECTILE_H_