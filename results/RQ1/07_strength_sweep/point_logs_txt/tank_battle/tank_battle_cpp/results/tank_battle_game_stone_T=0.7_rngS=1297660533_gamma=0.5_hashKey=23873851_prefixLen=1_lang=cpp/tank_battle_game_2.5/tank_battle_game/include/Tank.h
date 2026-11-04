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
   * @brief Constructs a new Tank object with default position.
   */
  Tank();

  /**
   * @brief Moves the tank by the specified distance.
   * @param distance The distance to move the tank.
   */
  void Move(int distance);

  /**
   * @brief Fires a projectile from the tank.
   * @return A pointer to the newly created projectile.
   */
  class Projectile* Fire();

  /**
   * @brief Gets the current position of the tank.
   * @return The current position of the tank.
   */
  int GetPosition() const;

 private:
  int position_;  //!< The current position of the tank.
};

#endif  // INCLUDE_TANK_H_