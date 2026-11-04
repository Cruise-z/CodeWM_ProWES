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

#include "Tank.h"

/**
 * @brief Represents a projectile entity in the game.
 * 
 * This class encapsulates the behavior of a projectile including its position
 * and movement capabilities, as well as collision detection with tanks.
 */
class Projectile {
 public:
  /**
   * @brief Constructs a new Projectile object at the origin (0, 0).
   */
  Projectile();

  /**
   * @brief Constructs a new Projectile object at the specified position.
   * 
   * @param x The initial x-coordinate of the projectile
   * @param y The initial y-coordinate of the projectile
   */
  Projectile(int x, int y);

  /**
   * @brief Moves the projectile forward by one unit in its current direction.
   */
  void move();

  /**
   * @brief Checks if the projectile has collided with a tank.
   * 
   * @param tank The tank to check collision against
   * @return true if collision occurred, false otherwise
   */
  bool check_collision(const Tank& tank) const;

  /**
   * @brief Gets the current x-coordinate of the projectile.
   * 
   * @return The x-coordinate of the projectile
   */
  int get_x() const;

  /**
   * @brief Gets the current y-coordinate of the projectile.
   * 
   * @return The y-coordinate of the projectile
   */
  int get_y() const;

 private:
  int x_;  ///< The x-coordinate of the projectile
  int y_;  ///< The y-coordinate of the projectile
};

#endif  // INCLUDE_PROJECTILE_H_