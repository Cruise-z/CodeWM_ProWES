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
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities.
 */
class Tank {
 public:
  /**
   * @brief Construct a new Tank object.
   * 
   * Initializes the tank with default position and state.
   */
  Tank();

  /**
   * @brief Move the tank in the specified direction.
   * 
   * Updates the tank's position based on movement commands.
   */
  void move();

  /**
   * @brief Fire a projectile from the tank.
   * 
   * Creates and launches a new projectile from the tank's current position.
   * 
   * @return Projectile* Pointer to the newly created projectile
   */
  class Projectile* fire();

 private:
  int x_position_;  ///< X coordinate of the tank's position
  int y_position_;  ///< Y coordinate of the tank's position
  int health_;      ///< Current health points of the tank
};

#endif  // INCLUDE_TANK_H_