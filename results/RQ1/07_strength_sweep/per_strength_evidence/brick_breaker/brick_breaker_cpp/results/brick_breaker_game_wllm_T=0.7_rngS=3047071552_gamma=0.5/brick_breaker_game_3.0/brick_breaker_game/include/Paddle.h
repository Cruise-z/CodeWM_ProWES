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

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

/**
 * @brief Represents the player paddle in the game.
 * 
 * This class encapsulates the paddle's position, size, and movement behavior.
 */
class Paddle {
 public:
  /**
   * @brief Constructs a new Paddle object with default position and size.
   */
  Paddle();

  /**
   * @brief Moves the paddle horizontally.
   * 
   * Updates the paddle's x-coordinate based on the given offset.
   * 
   * @param offset The amount to move the paddle (positive = right, negative = left).
   */
  void move(int offset);

  /**
   * @brief Gets the current x-coordinate of the paddle.
   * 
   * @return int The x-coordinate of the paddle's position.
   */
  int getX() const;

  /**
   * @brief Gets the current y-coordinate of the paddle.
   * 
   * @return int The y-coordinate of the paddle's position.
   */
  int getY() const;

  /**
   * @brief Sets the paddle's position.
   * 
   * @param x The new x-coordinate.
   * @param y The new y-coordinate.
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the width of the paddle.
   * 
   * @return int The width of the paddle.
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the paddle.
   * 
   * @return int The height of the paddle.
   */
  int getHeight() const;

 private:
  int x_;       /**< The x-coordinate of the paddle's position */
  int y_;       /**< The y-coordinate of the paddle's position */
  int width_;   /**< The width of the paddle */
  int height_;  /**< The height of the paddle */
};

#endif  // INCLUDE_PADDLE_H_