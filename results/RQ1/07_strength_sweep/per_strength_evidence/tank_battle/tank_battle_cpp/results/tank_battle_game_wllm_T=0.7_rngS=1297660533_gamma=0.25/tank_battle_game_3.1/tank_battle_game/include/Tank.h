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
 * This class encapsulates the behavior of a tank including movement and firing capabilities.
 */
class Tank {
 public:
  /**
   * @brief Constructs a new Tank object at position (0, 0).
   */
  Tank();

  /**
   * @brief Moves the tank by the specified offset.
   * 
   * @param dx The change in x-coordinate
   * @param dy The change in y-coordinate
   */
  void move(int dx, int dy);

  /**
   * @brief Fires a projectile from the tank's current position.
   * 
   * @return A new Projectile object fired from the tank's position
   */
  class Projectile fire();

  /**
   * @brief Gets the current x-coordinate of the tank.
   * 
   * @return The x-coordinate
   */
  int get_x() const;

  /**
   * @brief Gets the current y-coordinate of the tank.
   * 
   * @return The y-coordinate
   */
  int get_y() const;

 private:
  int x_;  ///< The current x-coordinate of the tank
  int y_;  ///< The current y-coordinate of the tank
};

#endif  // INCLUDE_TANK_H_