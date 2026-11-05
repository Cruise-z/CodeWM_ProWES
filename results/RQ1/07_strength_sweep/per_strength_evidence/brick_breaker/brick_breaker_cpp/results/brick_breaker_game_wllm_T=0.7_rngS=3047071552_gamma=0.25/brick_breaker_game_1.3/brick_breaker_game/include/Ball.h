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
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position and velocity.
   */
  Ball();

  /**
   * @brief Move the ball according to its current velocity.
   */
  void move();

  /**
   * @brief Get the current position of the ball.
   * 
   * @return std::pair<int, int> The x and y coordinates of the ball.
   */
  std::pair<int, int> getPosition() const;

  /**
   * @brief Set the position of the ball.
   * 
   * @param x The x coordinate.
   * @param y The y coordinate.
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the current velocity of the ball.
   * 
   * @return std::pair<int, int> The velocity in x and y directions.
   */
  std::pair<int, int> getVelocity() const;

  /**
   * @brief Set the velocity of the ball.
   * 
   * @param x The velocity in x direction.
   * @param y The velocity in y direction.
   */
  void setVelocity(int x, int y);

 private:
  std::pair<int, int> position_;  /**< The current position of the ball */
  std::pair<int, int> velocity_;  /**< The velocity of the ball in x and y directions */
};

#endif  // INCLUDE_BALL_H_