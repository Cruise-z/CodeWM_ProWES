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
 * @brief Represents a projectile entity in the game.
 * 
 * This class encapsulates the behavior of a projectile including its position
 * and movement capabilities, as well as collision detection.
 */
class Projectile {
 public:
  /**
   * @brief Constructs a new Projectile object at the specified position.
   * 
   * @param x Initial x-coordinate
   * @param y Initial y-coordinate
   */
  Projectile(int x = 0, int y = 0);

  /**
   * @brief Moves the projectile by the specified offset.
   * 
   * @param dx Change in x-coordinate
   * @param dy Change in y-coordinate
   */
  void move(int dx, int dy);

  /**
   * @brief Gets the current x-coordinate of the projectile.
   * 
   * @return Current x-coordinate
   */
  int get_x() const;

  /**
   * @brief Gets the current y-coordinate of the projectile.
   * 
   * @return Current y-coordinate
   */
  int get_y() const;

  /**
   * @brief Checks if the projectile collides with a target at the specified position.
   * 
   * @param target_x X-coordinate of the target
   * @param target_y Y-coordinate of the target
   * @return true if collision occurs, false otherwise
   */
  bool check_collision(int target_x, int target_y) const;

 private:
  int x_;  ///< Current x-coordinate of the projectile
  int y_;  ///< Current y-coordinate of the projectile
};

#endif  // INCLUDE_PROJECTILE_H_