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
 * @brief Represents a brick in the game.
 * 
 * This class encapsulates the brick's position, dimensions, and state (alive/dead).
 */
class Brick {
 public:
  /**
   * @brief Constructs a new Brick object with default position and state.
   */
  Brick();

  /**
   * @brief Destroys the brick, marking it as dead.
   * 
   * This method sets the brick's alive status to false.
   */
  void destroy();

  /**
   * @brief Sets the brick's position.
   * 
   * @param x The new x-coordinate of the brick.
   * @param y The new y-coordinate of the brick.
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the brick's current x-coordinate.
   * 
   * @return The x-coordinate of the brick.
   */
  int getPositionX() const;

  /**
   * @brief Gets the brick's current y-coordinate.
   * 
   * @return The y-coordinate of the brick.
   */
  int getPositionY() const;

  /**
   * @brief Gets the brick's width.
   * 
   * @return The width of the brick.
   */
  int getWidth() const;

  /**
   * @brief Gets the brick's height.
   * 
   * @return The height of the brick.
   */
  int getHeight() const;

  /**
   * @brief Checks if the brick is still alive.
   * 
   * @return true if the brick is alive, false otherwise.
   */
  bool isAlive() const;

 private:
  int x_;       /**< The x-coordinate of the brick's position */
  int y_;       /**< The y-coordinate of the brick's position */
  int width_;   /**< The width of the brick */
  int height_;  /**< The height of the brick */
  bool alive_;  /**< Indicates whether the brick is alive or destroyed */
};

#endif  // INCLUDE_BRICK_H_