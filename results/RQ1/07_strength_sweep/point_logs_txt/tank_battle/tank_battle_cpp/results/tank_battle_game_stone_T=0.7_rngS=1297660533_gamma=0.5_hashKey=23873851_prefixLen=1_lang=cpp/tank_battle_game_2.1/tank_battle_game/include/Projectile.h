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

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
 public:
  /**
   * @brief Constructs a new Projectile object.
   * 
   * Initializes the projectile with default position and state.
   */
  Projectile();

  /**
   * @brief Moves the projectile in the game world.
   * 
   * Updates the projectile's position based on movement logic.
   */
  void move();

  /**
   * @brief Checks for collisions with other game objects.
   * 
   * Determines if the projectile has collided with any other entities
   * in the game world.
   * 
   * @return true if a collision occurred, false otherwise.
   */
  bool check_collision();

 private:
  int x_position_;    /**< The x-coordinate of the projectile's position. */
  int y_position_;    /**< The y-coordinate of the projectile's position. */
  int velocity_x_;    /**< The horizontal velocity of the projectile. */
  int velocity_y_;    /**< The vertical velocity of the projectile. */
  bool active_;       /**< Indicates whether the projectile is currently active. */
};

#endif  // INCLUDE_PROJECTILE_H_