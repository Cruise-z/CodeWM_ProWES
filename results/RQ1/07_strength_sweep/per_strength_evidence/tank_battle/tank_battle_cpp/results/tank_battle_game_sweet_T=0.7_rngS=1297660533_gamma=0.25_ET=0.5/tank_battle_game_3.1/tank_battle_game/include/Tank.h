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
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior and state of a tank,
 * including its position and movement capabilities.
 */
class Tank {
 public:
  /**
   * @brief Construct a new Tank object
   * 
   * Initializes the tank at position (0, 0).
   */
  Tank();

  /**
   * @brief Move the tank to a new position
   * 
   * @param x New x coordinate
   * @param y New y coordinate
   */
  void move(int x, int y);

  /**
   * @brief Fire a projectile from the tank
   * 
   * @return Projectile A new projectile fired from the tank's position
   */
  class Projectile fire();

  /**
   * @brief Get the current x position of the tank
   * 
   * @return int The x coordinate
   */
  int get_x_position() const;

  /**
   * @brief Get the current y position of the tank
   * 
   * @return int The y coordinate
   */
  int get_y_position() const;

 private:
  int x_position_;  ///< Current x coordinate of the tank
  int y_position_;  ///< Current y coordinate of the tank
};

#endif  // INCLUDE_TANK_H_