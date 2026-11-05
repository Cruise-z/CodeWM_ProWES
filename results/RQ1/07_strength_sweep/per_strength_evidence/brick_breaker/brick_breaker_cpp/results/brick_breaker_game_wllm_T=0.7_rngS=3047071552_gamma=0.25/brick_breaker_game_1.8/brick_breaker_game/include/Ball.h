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
   * @brief Destroy the Ball object
   */
  ~Ball();

  /**
   * @brief Move the ball based on its current velocity.
   * 
   * @return std::string Status message
   */
  std::string move();

  /**
   * @brief Set the position of the ball.
   * 
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Set the velocity of the ball.
   * 
   * @param dx Change in X position per move
   * @param dy Change in Y position per move
   */
  void setVelocity(int dx, int dy);

  /**
   * @brief Get the current X position of the ball.
   * 
   * @return int X position
   */
  int getX() const;

  /**
   * @brief Get the current Y position of the ball.
   * 
   * @return int Y position
   */
  int getY() const;

  /**
   * @brief Get the current X velocity of the ball.
   * 
   * @return int X velocity
   */
  int getDX() const;

  /**
   * @brief Get the current Y velocity of the ball.
   * 
   * @return int Y velocity
   */
  int getDY() const;

 private:
  // Ball position and velocity
  int x_;
  int y_;
  int dx_;
  int dy_;
};

#endif  // INCLUDE_BALL_H_