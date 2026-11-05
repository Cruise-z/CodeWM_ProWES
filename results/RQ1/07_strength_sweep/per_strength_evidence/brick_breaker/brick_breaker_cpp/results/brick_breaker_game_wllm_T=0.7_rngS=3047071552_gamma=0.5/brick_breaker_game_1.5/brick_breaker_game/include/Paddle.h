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
 * This class encapsulates the paddle's position, width, height, and movement behavior.
 */
class Paddle {
 public:
  /**
   * @brief Constructs a new Paddle object with default position and dimensions.
   */
  Paddle();

  /**
   * @brief Moves the paddle to the left.
   * 
   * Updates the paddle's x-coordinate to move it leftward.
   */
  void moveLeft();

  /**
   * @brief Moves the paddle to the right.
   * 
   * Updates the paddle's x-coordinate to move it rightward.
   */
  void moveRight();

  /**
   * @brief Sets the paddle's position.
   * 
   * @param x The new x-coordinate of the paddle.
   * @param y The new y-coordinate of the paddle.
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the paddle's current x-coordinate.
   * 
   * @return The x-coordinate of the paddle.
   */
  int getPositionX() const;

  /**
   * @brief Gets the paddle's current y-coordinate.
   * 
   * @return The y-coordinate of the paddle.
   */
  int getPositionY() const;

  /**
   * @brief Gets the paddle's width.
   * 
   * @return The width of the paddle.
   */
  int getWidth() const;

  /**
   * @brief Gets the paddle's height.
   * 
   * @return The height of the paddle.
   */
  int getHeight() const;

 private:
  int x_;      /**< The x-coordinate of the paddle's position */
  int y_;      /**< The y-coordinate of the paddle's position */
  int width_;  /**< The width of the paddle */
  int height_; /**< The height of the paddle */
};

#endif  // INCLUDE_PADDLE_H_