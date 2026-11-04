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

#include <utility>

/**
 * @brief Represents a tank entity in the game.
 */
class Tank {
 public:
  /**
   * @brief Constructs a new Tank instance at position (0, 0).
   */
  Tank();

  /**
   * @brief Constructs a new Tank instance at the specified position.
   * 
   * @param x The initial x-coordinate of the tank.
   * @param y The initial y-coordinate of the tank.
   */
  Tank(int x, int y);

  /**
   * @brief Moves the tank to a new position.
   * 
   * @param x The new x-coordinate.
   * @param y The new y-coordinate.
   */
  void move(int x, int y);

  /**
   * @brief Fires a projectile from the tank's current position.
   * 
   * @return A Projectile object fired from the tank.
   */
  class Projectile fire() const;

  /**
   * @brief Gets the current position of the tank.
   * 
   * @return A pair representing the tank's position (x, y).
   */
  std::pair<int, int> get_position() const;

 private:
  std::pair<int, int> position_;
};

#endif  // INCLUDE_TANK_H_