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
   * @brief Construct a new Paddle object with default position (0, 0).
   */
  Paddle();

  /**
   * @brief Move the paddle horizontally.
   * @param delta_x Amount to move the paddle along the x-axis
   * @return std::pair<int, int> New position of the paddle.
   */
  std::pair<int, int> move(int delta_x);

  /**
   * @brief Get the current position of the paddle.
   * @return std::pair<int, int> Current position (x, y).
   */
  std::pair<int, int> getPosition() const;

  /**
   * @brief Set the position of the paddle.
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

 private:
  std::pair<int, int> position_;  ///< Current position of the paddle
  static constexpr int kWidth_ = 80;   ///< Width of the paddle
  static constexpr int kHeight_ = 10;  ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_