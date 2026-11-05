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

#ifndef INCLUDE_BALL_H_
#define INCLUDE_BALL_H_

#include <utility>

/**
 * @brief Represents the ball in the Pong game.
 *        Handles ball position and movement.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position (0, 0).
   */
  Ball();

  /**
   * @brief Move the ball according to its current velocity.
   * @return std::pair<int, int> New position of the ball.
   */
  std::pair<int, int> move();

  /**
   * @brief Get the current position of the ball.
   * @return std::pair<int, int> Current position (x, y).
   */
  std::pair<int, int> getPosition() const;

  /**
   * @brief Set the position of the ball.
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

 private:
  std::pair<int, int> position_;  ///< Current position of the ball
  std::pair<int, int> velocity_;  ///< Velocity of the ball (delta_x, delta_y)
};

#endif  // INCLUDE_BALL_H_