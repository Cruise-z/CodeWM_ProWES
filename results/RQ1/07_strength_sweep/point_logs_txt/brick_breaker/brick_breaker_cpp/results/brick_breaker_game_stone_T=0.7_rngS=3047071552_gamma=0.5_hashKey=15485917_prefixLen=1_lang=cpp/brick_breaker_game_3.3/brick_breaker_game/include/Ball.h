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
 *        Manages the ball's position and movement.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position and velocity.
   */
  Ball();

  /**
   * @brief Set the position of the ball.
   * @param x X coordinate of the ball's position.
   * @param y Y coordinate of the ball's position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the current position of the ball.
   * @return std::pair<int, int> The (x, y) coordinates of the ball.
   */
  std::pair<int, int> getPosition() const;

  /**
   * @brief Set the velocity of the ball.
   * @param dx Change in x position per move.
   * @param dy Change in y position per move.
   */
  void setVelocity(int dx, int dy);

  /**
   * @brief Get the current velocity of the ball.
   * @return std::pair<int, int> The (dx, dy) velocity components.
   */
  std::pair<int, int> getVelocity() const;

  /**
   * @brief Move the ball according to its current velocity.
   */
  void move();

 private:
  std::pair<int, int> position_;  ///< Current position of the ball (x, y)
  std::pair<int, int> velocity_;  ///< Velocity of the ball (dx, dy)
};

#endif  // INCLUDE_BALL_H_