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
 * @brief Represents the paddle in the Pong game.
 *        Handles paddle position and movement.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position.
   */
  Paddle();

  /**
   * @brief Set the position of the paddle.
   * @param x X coordinate of the paddle's position.
   * @param y Y coordinate of the paddle's position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Move the paddle left.
   * @return std::string Status message indicating successful movement.
   */
  std::string moveLeft();

  /**
   * @brief Move the paddle right.
   * @return std::string Status message indicating successful movement.
   */
  std::string moveRight();

  /**
   * @brief Get the current X position of the paddle.
   * @return int X coordinate of the paddle.
   */
  int getX() const;

  /**
   * @brief Get the current Y position of the paddle.
   * @return int Y coordinate of the paddle.
   */
  int getY() const;

 private:
  int x_;  ///< Current X position of the paddle
  int y_;  ///< Current Y position of the paddle
};

#endif  // INCLUDE_PADDLE_H_