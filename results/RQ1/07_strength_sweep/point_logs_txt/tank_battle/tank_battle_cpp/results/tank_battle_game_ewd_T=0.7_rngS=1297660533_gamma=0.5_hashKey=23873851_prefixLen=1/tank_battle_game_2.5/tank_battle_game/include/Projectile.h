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
 * @brief Projectile entity class
 * 
 * This class represents a projectile in the game with movement and collision detection capabilities.
 */
class Projectile {
 public:
  /**
   * @brief Construct a new Projectile object at a given position
   * 
   * @param x The initial X coordinate
   * @param y The initial Y coordinate
   */
  explicit Projectile(int x, int y);

  /**
   * @brief Move the projectile one step forward
   * 
   * The projectile moves upward (increasing y-coordinate) by one unit each call.
   */
  void move();

  /**
   * @brief Get the current position of the projectile
   * 
   * @return Position The current position of the projectile
   */
  Position get_position() const;

  /**
   * @brief Check if the projectile has collided with a tank
   * 
   * @param tank The tank to check collision against
   * @return true If the projectile and tank are at the same position
   * @return false If the projectile and tank are at different positions
   */
  bool check_collision(const Tank& tank) const;

 private:
  Position position_;  /**< Current position of the projectile */
};

#endif  // INCLUDE_PROJECTILE_H_