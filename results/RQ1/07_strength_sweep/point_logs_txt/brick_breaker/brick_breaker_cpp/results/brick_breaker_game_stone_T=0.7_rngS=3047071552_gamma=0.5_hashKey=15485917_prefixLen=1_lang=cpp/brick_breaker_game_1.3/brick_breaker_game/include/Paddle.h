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

#include <string>

/**
 * @brief Paddle class represents the player-controlled paddle entity.
 * 
 * This class encapsulates the properties and behaviors of the paddle in the
 * Pong game, including position, movement logic, and boundary constraints.
 */
class Paddle {
 public:
  /**
   * @brief Constructs a new Paddle instance with default position.
   * 
   * Initializes the paddle at the bottom center of the screen.
   */
  Paddle();

  /**
   * @brief Moves the paddle left or right.
   * 
   * Updates the paddle's position based on the input direction. The paddle
   * is constrained within the game boundaries.
   * 
   * @param direction The direction to move (-1 for left, 1 for right).
   * @return std::string A status message indicating the result of the move operation.
   */
  std::string move(int direction);

  /**
   * @brief Sets the position of the paddle.
   * 
   * @param x The x-coordinate of the paddle's new position.
   * @param y The y-coordinate of the paddle's new position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the current x-coordinate of the paddle.
   * 
   * @return int The x-coordinate of the paddle.
   */
  int getX() const;

  /**
   * @brief Gets the current y-coordinate of the paddle.
   * 
   * @return int The y-coordinate of the paddle.
   */
  int getY() const;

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
  // Paddle properties
  int x_;         ///< Current x-coordinate of the paddle
  int y_;         ///< Current y-coordinate of the paddle
  int width_;     ///< Width of the paddle
  int height_;    ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_