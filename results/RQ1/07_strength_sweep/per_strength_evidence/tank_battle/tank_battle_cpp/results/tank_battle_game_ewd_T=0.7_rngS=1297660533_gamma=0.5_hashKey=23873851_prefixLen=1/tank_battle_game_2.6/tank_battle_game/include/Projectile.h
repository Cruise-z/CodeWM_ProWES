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
 */
class Projectile {
 public:
  /**
   * @brief Constructs a new Projectile object at position (0, 0) with zero velocity.
   */
  Projectile();

  /**
   * @brief Constructs a new Projectile object at the specified position with specified velocity.
   * @param x The initial x-coordinate.
   * @param y The initial y-coordinate.
   * @param vel_x The x-component of the projectile's velocity.
   * @param vel_y The y-component of the projectile's velocity.
   */
  Projectile(int x, int y, int vel_x, int vel_y);

  /**
   * @brief Moves the projectile according to its velocity.
   */
  void move();

  /**
   * @brief Gets the current x-coordinate of the projectile.
   * @return The x-coordinate.
   */
  int get_x() const;

  /**
   * @brief Gets the current y-coordinate of the projectile.
   * @return The y-coordinate.
   */
  int get_y() const;

  /**
   * @brief Checks if the projectile has collided with another object.
   * @param other_x The x-coordinate of the other object.
   * @param other_y The y-coordinate of the other object.
   * @return True if a collision occurred, false otherwise.
   */
  bool check_collision(int other_x, int other_y) const;

 private:
  int x_;
  int y_;
  int vel_x_;
  int vel_y_;
};

#endif  // INCLUDE_PROJECTILE_H_