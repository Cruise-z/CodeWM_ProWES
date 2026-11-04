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
 * 
 * This class manages the ball's position, velocity, and movement logic.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position and velocity.
   */
  Ball();

  /**
   * @brief Move the ball according to its current velocity.
   * 
   * Updates the ball's position based on its velocity.
   * 
   * @return std::string Status message of the movement operation.
   */
  std::string move();

  /**
   * @brief Set the ball's position.
   * 
   * @param x X coordinate of the ball's position.
   * @param y Y coordinate of the ball's position.
   */
  void set_position(int x, int y);

  /**
   * @brief Set the ball's velocity.
   * 
   * @param dx Change in x position per move.
   * @param dy Change in y position per move.
   */
  void set_velocity(int dx, int dy);

  /**
   * @brief Get the ball's current x position.
   * 
   * @return int Current x position.
   */
  int get_x() const;

  /**
   * @brief Get the ball's current y position.
   * 
   * @return int Current y position.
   */
  int get_y() const;

 private:
  int x_;      ///< Current x position of the ball
  int y_;      ///< Current y position of the ball
  int dx_;     ///< Velocity in x direction
  int dy_;     ///< Velocity in y direction
};

#endif  // INCLUDE_BALL_H_