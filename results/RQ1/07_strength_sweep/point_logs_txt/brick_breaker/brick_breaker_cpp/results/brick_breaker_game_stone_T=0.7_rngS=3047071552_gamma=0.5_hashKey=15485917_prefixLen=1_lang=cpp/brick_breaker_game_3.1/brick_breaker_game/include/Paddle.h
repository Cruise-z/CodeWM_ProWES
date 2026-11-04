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

#include <utility>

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
   * @brief Move the paddle to the left.
   * @return std::string Status message
   */
  std::string moveLeft();

  /**
   * @brief Move the paddle to the right.
   * @return std::string Status message
   */
  std::string moveRight();

  /**
   * @brief Set the position of the paddle.
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the current position of the paddle.
   * @return std::pair<int, int> Pair of (x, y) coordinates
   */
  std::pair<int, int> getPosition() const;

 private:
  std::pair<int, int> position_;  ///< Current position of the paddle (x, y)
  static constexpr int kWidth_ = 80;   ///< Width of the paddle
  static constexpr int kHeight_ = 10;  ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_