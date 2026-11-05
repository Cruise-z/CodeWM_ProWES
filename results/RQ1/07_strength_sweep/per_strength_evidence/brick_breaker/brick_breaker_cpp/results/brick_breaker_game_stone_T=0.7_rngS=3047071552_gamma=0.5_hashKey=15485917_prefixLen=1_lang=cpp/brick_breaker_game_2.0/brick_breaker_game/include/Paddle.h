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
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position.
   */
  Paddle();

  /**
   * @brief Move the paddle left or right.
   * 
   * @return std::string Result of the movement operation.
   */
  std::string move();

  /**
   * @brief Set the position of the paddle.
   * 
   * @param x X coordinate of the paddle's position.
   * @param y Y coordinate of the paddle's position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the current X position of the paddle.
   * 
   * @return int X coordinate of the paddle's position.
   */
  int getX() const;

  /**
   * @brief Get the current Y position of the paddle.
   * 
   * @return int Y coordinate of the paddle's position.
   */
  int getY() const;

 private:
  int x_;      ///< X coordinate of the paddle's position.
  int y_;      ///< Y coordinate of the paddle's position.
  int dx_;     ///< Change in X position per move.
  int dy_;     ///< Change in Y position per move.
};

#endif  // INCLUDE_PADDLE_H_