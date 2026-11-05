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
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement logic.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default properties
   * 
   * Initializes the ball with default position (0, 0) and velocity (1, 1)
   */
  Ball();

  /**
   * @brief Move the ball according to its current velocity
   * 
   * Updates the ball's position based on its current velocity.
   * This method should be called each frame to animate the ball.
   */
  void move();

  /**
   * @brief Get the current x position of the ball
   * 
   * @return float The x coordinate of the ball's position
   */
  float get_x() const;

  /**
   * @brief Get the current y position of the ball
   * 
   * @return float The y coordinate of the ball's position
   */
  float get_y() const;

  /**
   * @brief Get the current x velocity of the ball
   * 
   * @return float The x component of the ball's velocity
   */
  float get_velocity_x() const;

  /**
   * @brief Get the current y velocity of the ball
   * 
   * @return float The y component of the ball's velocity
   */
  float get_velocity_y() const;

  /**
   * @brief Set the ball's position
   * 
   * @param x The new x coordinate
   * @param y The new y coordinate
   */
  void set_position(float x, float y);

  /**
   * @brief Set the ball's velocity
   * 
   * @param vx The new x velocity
   * @param vy The new y velocity
   */
  void set_velocity(float vx, float vy);

 private:
  std::pair<float, float> position_;  ///< Current position (x, y)
  std::pair<float, float> velocity_;  ///< Current velocity (vx, vy)
};

#endif  // INCLUDE_BALL_H_