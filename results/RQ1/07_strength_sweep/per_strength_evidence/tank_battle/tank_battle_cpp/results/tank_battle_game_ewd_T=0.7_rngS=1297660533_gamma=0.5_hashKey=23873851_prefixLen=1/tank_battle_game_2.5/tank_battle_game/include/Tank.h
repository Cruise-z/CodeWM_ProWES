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
 * @brief Structure representing a 2D position
 */
struct Position {
  int x;  /**< X coordinate */
  int y;  /**< Y coordinate */
};

/**
 * @brief Tank entity class
 * 
 * This class represents a tank in the game with movement and firing capabilities.
 */
class Tank {
 public:
  /**
   * @brief Construct a new Tank object at origin (0, 0)
   */
  Tank();

  /**
   * @brief Move the tank to a new position
   * 
   * @param x The new X coordinate
   * @param y The new Y coordinate
   */
  void move(int x, int y);

  /**
   * @brief Get the current position of the tank
   * 
   * @return Position The current position of the tank
   */
  Position get_position() const;

  /**
   * @brief Fire a projectile from the tank's current position
   * 
   * @return Projectile The newly created projectile
   */
  class Projectile fire() const;

 private:
  Position position_;  /**< Current position of the tank */
};

#endif  // INCLUDE_TANK_H_