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
 * @brief Brick class represents a destructible brick in the game.
 * 
 * This class encapsulates the properties and behaviors of a brick in the
 * Pong game, including its state (alive/dead), position, and destruction logic.
 */
class Brick {
 public:
  /**
   * @brief Constructs a new Brick instance with default position and alive state.
   * 
   * Initializes the brick at a default position and marks it as alive.
   */
  Brick();

  /**
   * @brief Destroys the brick.
   * 
   * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
   * 
   * @return std::string A status message indicating the result of the destroy operation.
   */
  std::string destroy();

  /**
   * @brief Checks if the brick is still alive.
   * 
   * @return bool True if the brick is alive, false otherwise.
   */
  bool isAlive() const;

  /**
   * @brief Sets the position of the brick.
   * 
   * @param x The x-coordinate of the brick's new position.
   * @param y The y-coordinate of the brick's new position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the current x-coordinate of the brick.
   * 
   * @return int The x-coordinate of the brick.
   */
  int getX() const;

  /**
   * @brief Gets the current y-coordinate of the brick.
   * 
   * @return int The y-coordinate of the brick.
   */
  int getY() const;

  /**
   * @brief Gets the width of the brick.
   * 
   * @return int The width of the brick.
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the brick.
   * 
   * @return int The height of the brick.
   */
  int getHeight() const;

 private:
  // Brick properties
  int x_;         ///< Current x-coordinate of the brick
  int y_;         ///< Current y-coordinate of the brick
  int width_;     ///< Width of the brick
  int height_;    ///< Height of the brick
  bool alive_;    ///< State indicating if the brick is alive or destroyed
};

#endif  // INCLUDE_BRICK_H_