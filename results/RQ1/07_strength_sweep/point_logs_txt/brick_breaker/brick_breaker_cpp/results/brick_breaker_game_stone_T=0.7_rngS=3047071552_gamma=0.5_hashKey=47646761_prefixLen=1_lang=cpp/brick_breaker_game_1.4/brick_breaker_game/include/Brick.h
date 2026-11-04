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

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

/**
 * @brief Represents a brick in the game that can be destroyed.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object.
   */
  Brick();

  /**
   * @brief Destroy the brick.
   */
  void destroy();

  /**
   * @brief Check if the brick is still alive.
   * 
   * @return true If the brick is alive.
   * @return false If the brick has been destroyed.
   */
  bool isAlive() const;

  /**
   * @brief Get the x-coordinate of the brick's position.
   * 
   * @return int The x-coordinate.
   */
  int getPositionX() const;

  /**
   * @brief Get the y-coordinate of the brick's position.
   * 
   * @return int The y-coordinate.
   */
  int getPositionY() const;

  /**
   * @brief Set the position of the brick.
   * 
   * @param x The new x-coordinate.
   * @param y The new y-coordinate.
   */
  void setPosition(int x, int y);

 private:
  int x_;     ///< The x-coordinate of the brick's position.
  int y_;     ///< The y-coordinate of the brick's position.
  bool alive_;///< Whether the brick is currently alive.
};

#endif  // INCLUDE_BRICK_H_