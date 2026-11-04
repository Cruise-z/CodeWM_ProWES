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
 * @brief Represents a brick in the game
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object
   */
  Brick();

  /**
   * @brief Destroy the brick
   */
  void destroy();

  /**
   * @brief Check if the brick is still alive
   * 
   * @return true if the brick is alive
   * @return false if the brick is destroyed
   */
  bool isAlive() const;

  /**
   * @brief Get the x position of the brick
   * 
   * @return int The x position
   */
  int getPositionX() const;

  /**
   * @brief Get the y position of the brick
   * 
   * @return int The y position
   */
  int getPositionY() const;

  /**
   * @brief Set the position of the brick
   * 
   * @param x The x coordinate
   * @param y The y coordinate
   */
  void setPosition(int x, int y);

 private:
  int x_;          ///< The x position of the brick
  int y_;          ///< The y position of the brick
  bool alive_;     ///< Whether the brick is alive or destroyed
};

#endif  // INCLUDE_BRICK_H_