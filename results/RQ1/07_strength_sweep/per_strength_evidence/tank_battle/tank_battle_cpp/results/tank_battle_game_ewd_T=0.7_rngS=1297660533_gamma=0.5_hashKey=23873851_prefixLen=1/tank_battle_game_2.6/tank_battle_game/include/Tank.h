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
 */
class Tank {
 public:
  /**
   * @brief Constructs a new Tank object at position (0, 0).
   */
  Tank();

  /**
   * @brief Constructs a new Tank object at the specified position.
   * @param x The initial x-coordinate.
   * @param y The initial y-coordinate.
   */
  Tank(int x, int y);

  /**
   * @brief Moves the tank to a new position.
   * @param x The new x-coordinate.
   * @param y The new y-coordinate.
   */
  void move(int x, int y);

  /**
   * @brief Gets the current x-coordinate of the tank.
   * @return The x-coordinate.
   */
  int get_x() const;

  /**
   * @brief Gets the current y-coordinate of the tank.
   * @return The y-coordinate.
   */
  int get_y() const;

  /**
   * @brief Fires a projectile from the tank's current position.
   * @param direction_x The x-component of the projectile's direction.
   * @param direction_y The y-component of the projectile's direction.
   * @return A new Projectile object.
   */
  Projectile fire(int direction_x, int direction_y) const;

 private:
  int x_;
  int y_;
};

#endif  // INCLUDE_TANK_H_