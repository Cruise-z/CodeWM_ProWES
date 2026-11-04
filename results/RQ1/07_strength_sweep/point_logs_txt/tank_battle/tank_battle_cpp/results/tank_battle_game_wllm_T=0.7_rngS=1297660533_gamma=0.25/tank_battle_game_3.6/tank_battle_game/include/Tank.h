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

#ifndef INCLUDE_TANK_H_
#define INCLUDE_TANK_H_

/**
 * @brief Represents a tank entity in the game.
 * 
 * This class encapsulates the behavior of a tank including its position
 * and movement capabilities.
 */
class Tank {
 public:
  /**
   * @brief Construct a new Tank object at the specified position.
   * 
   * @param x Initial x coordinate of the tank
   * @param y Initial y coordinate of the tank
   */
  explicit Tank(int x = 0, int y = 0);

  /**
   * @brief Move the tank by the specified offset.
   * 
   * @param dx Change in x coordinate
   * @param dy Change in y coordinate
   */
  void move(int dx, int dy);

  /**
   * @brief Fire a projectile from the tank's position.
   * 
   * @return A new Projectile object fired from the tank's current position
   */
  class Projectile fire() const;

  /**
   * @brief Get the current x coordinate of the tank.
   * 
   * @return Current x coordinate
   */
  int get_x() const;

  /**
   * @brief Get the current y coordinate of the tank.
   * 
   * @return Current y coordinate
   */
  int get_y() const;

 private:
  int x_; /**< Current x coordinate of the tank */
  int y_; /**< Current y coordinate of the tank */
};

#endif  // INCLUDE_TANK_H_