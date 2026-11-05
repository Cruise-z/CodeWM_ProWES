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
 * @brief Paddle entity in the game
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object
   */
  Paddle();

  /**
   * @brief Move the paddle to the right
   * @return std::string Status message
   */
  std::string moveRight();

  /**
   * @brief Move the paddle to the left
   * @return std::string Status message
   */
  std::string moveLeft();

  /**
   * @brief Set the position of the paddle
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the X coordinate of the paddle
   * @return int X coordinate
   */
  int getX() const;

  /**
   * @brief Get the Y coordinate of the paddle
   * @return int Y coordinate
   */
  int getY() const;

 private:
  int x_;      ///< X coordinate of the paddle
  int y_;      ///< Y coordinate of the paddle
  static constexpr int kDefaultWidth = 60;  ///< Default width of the paddle
  static constexpr int kDefaultHeight = 10; ///< Default height of the paddle
};

#endif  // INCLUDE_PADDLE_H_