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

#include <string>

/**
 * @brief Represents the ball in the Pong game.
 *        Handles ball position, velocity, and movement.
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
   * @brief Set the velocity of the ball.
   * @param dx Change in x position per move.
   * @param dy Change in y position per move.
   */
  void setVelocity(int dx, int dy);

  /**
   * @brief Move the ball according to its current velocity.
   * @return std::string Status message indicating successful movement.
   */
  std::string move();

  /**
   * @brief Get the current X position of the ball.
   * @return int X coordinate of the ball.
   */
  int getX() const;

  /**
   * @brief Get the current Y position of the ball.
   * @return int Y coordinate of the ball.
   */
  int getY() const;

 private:
  int x_;      ///< Current X position of the ball
  int y_;      ///< Current Y position of the ball
  int dx_;     ///< Velocity in X direction
  int dy_;     ///< Velocity in Y direction
};

#endif  // INCLUDE_BALL_H_