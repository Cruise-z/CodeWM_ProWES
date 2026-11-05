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

#include <string>

/**
 * @brief Represents a brick in the Pong game.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and alive status.
   */
  Brick();

  /**
   * @brief Destroy the brick.
   * 
   * @return std::string Result of the destruction operation.
   */
  std::string destroy();

  /**
   * @brief Check if the brick is still alive.
   * 
   * @return true If the brick is alive.
   * @return false If the brick has been destroyed.
   */
  bool isAlive() const;

  /**
   * @brief Set the position of the brick.
   * 
   * @param x X coordinate of the brick's position.
   * @param y Y coordinate of the brick's position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the current X position of the brick.
   * 
   * @return int X coordinate of the brick's position.
   */
  int getX() const;

  /**
   * @brief Get the current Y position of the brick.
   * 
   * @return int Y coordinate of the brick's position.
   */
  int getY() const;

 private:
  int x_;         ///< X coordinate of the brick's position.
  int y_;         ///< Y coordinate of the brick's position.
  bool alive_;    ///< Whether the brick is currently alive or destroyed.
};

#endif  // INCLUDE_BRICK_H_