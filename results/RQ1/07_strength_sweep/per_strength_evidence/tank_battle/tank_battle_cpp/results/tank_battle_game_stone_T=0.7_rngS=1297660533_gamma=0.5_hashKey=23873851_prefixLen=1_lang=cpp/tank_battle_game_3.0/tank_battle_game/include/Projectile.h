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

#include <utility>

/**
 * @brief Represents a projectile entity in the game.
 */
class Projectile {
 public:
  /**
   * @brief Constructs a new Projectile instance.
   * 
   * @param x The initial x-coordinate of the projectile.
   * @param y The initial y-coordinate of the projectile.
   * @param vel_x The x-component of the projectile's velocity.
   * @param vel_y The y-component of the projectile's velocity.
   */
  Projectile(int x, int y, int vel_x, int vel_y);

  /**
   * @brief Moves the projectile based on its velocity.
   */
  void move();

  /**
   * @brief Checks if the projectile has collided with a target.
   * 
   * @param target_x The x-coordinate of the target.
   * @param target_y The y-coordinate of the target.
   * @return True if a collision occurred, false otherwise.
   */
  bool check_collision(int target_x, int target_y) const;

  /**
   * @brief Gets the current position of the projectile.
   * 
   * @return A pair representing the projectile's position (x, y).
   */
  std::pair<int, int> get_position() const;

  /**
   * @brief Gets the velocity of the projectile.
   * 
   * @return A pair representing the projectile's velocity (vel_x, vel_y).
   */
  std::pair<int, int> get_velocity() const;

 private:
  std::pair<int, int> position_;
  std::pair<int, int> velocity_;
};

#endif  // INCLUDE_PROJECTILE_H_