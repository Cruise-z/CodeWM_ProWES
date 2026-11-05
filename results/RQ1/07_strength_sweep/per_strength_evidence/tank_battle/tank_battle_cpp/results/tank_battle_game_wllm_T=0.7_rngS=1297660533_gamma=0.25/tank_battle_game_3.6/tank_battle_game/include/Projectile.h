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
 * This class encapsulates the behavior of a projectile including its position,
 * movement, and collision detection capabilities.
 */
class Projectile {
 public:
  /**
   * @brief Construct a new Projectile object at the specified position and 
   *        with the specified direction.
   * 
   * @param x Initial x coordinate of the projectile
   * @param y Initial y coordinate of the projectile
   * @param dx X component of the projectile's direction vector
   * @param dy Y component of the projectile's direction vector
   */
  explicit Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

  /**
   * @brief Move the projectile according to its velocity.
   */
  void move();

  /**
   * @brief Check if the projectile has collided with a target.
   * 
   * @param target_x X coordinate of the target
   * @param target_y Y coordinate of the target
   * @return true if collision occurred, false otherwise
   */
  bool check_collision(int target_x, int target_y) const;

  /**
   * @brief Get the current x coordinate of the projectile.
   * 
   * @return Current x coordinate
   */
  int get_x() const;

  /**
   * @brief Get the current y coordinate of the projectile.
   * 
   * @return Current y coordinate
   */
  int get_y() const;

  /**
   * @brief Get the x component of the projectile's direction vector.
   * 
   * @return X component of direction vector
   */
  int get_dx() const;

  /**
   * @brief Get the y component of the projectile's direction vector.
   * 
   * @return Y component of direction vector
   */
  int get_dy() const;

 private:
  int x_; /**< Current x coordinate of the projectile */
  int y_; /**< Current y coordinate of the projectile */
  int dx_; /**< X component of the projectile's direction vector */
  int dy_; /**< Y component of the projectile's direction vector */
};

#endif  // INCLUDE_PROJECTILE_H_