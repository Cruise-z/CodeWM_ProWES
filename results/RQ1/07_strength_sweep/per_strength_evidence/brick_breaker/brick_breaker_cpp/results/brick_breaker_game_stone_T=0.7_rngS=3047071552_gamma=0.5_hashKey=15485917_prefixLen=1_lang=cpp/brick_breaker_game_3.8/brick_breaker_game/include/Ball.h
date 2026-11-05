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
   * @brief Move the ball according to its current velocity.
   * @return std::string indicating movement result
   */
  std::string move();

  /**
   * @brief Set the ball's position.
   * @param x X coordinate
   * @param y Y coordinate
   */
  void set_position(int x, int y);

  /**
   * @brief Set the ball's velocity.
   * @param dx Delta X velocity
   * @param dy Delta Y velocity
   */
  void set_velocity(int dx, int dy);

  /**
   * @brief Get the ball's X position.
   * @return int X position
   */
  int get_x() const;

  /**
   * @brief Get the ball's Y position.
   * @return int Y position
   */
  int get_y() const;

  /**
   * @brief Get the ball's X velocity.
   * @return int X velocity
   */
  int get_dx() const;

  /**
   * @brief Get the ball's Y velocity.
   * @return int Y velocity
   */
  int get_dy() const;

 private:
  int x_;      ///< X position of the ball
  int y_;      ///< Y position of the ball
  int dx_;     ///< X velocity of the ball
  int dy_;     ///< Y velocity of the ball
};

#endif  // INCLUDE_BALL_H_