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
 * This class encapsulates the ball's position, velocity, and movement behavior.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position and velocity.
   */
  Ball();

  /**
   * @brief Destroy the Ball object.
   */
  ~Ball();

  /**
   * @brief Move the ball based on its current velocity.
   * 
   * @return std::string Status message of the ball movement
   */
  std::string move();

  /**
   * @brief Get the current x position of the ball.
   * 
   * @return float The x coordinate of the ball
   */
  float get_x() const;

  /**
   * @brief Get the current y position of the ball.
   * 
   * @return float The y coordinate of the ball
   */
  float get_y() const;

  /**
   * @brief Set the x position of the ball.
   * 
   * @param x The new x coordinate
   */
  void set_x(float x);

  /**
   * @brief Set the y position of the ball.
   * 
   * @param y The new y coordinate
   */
  void set_y(float y);

  /**
   * @brief Get the current x velocity of the ball.
   * 
   * @return float The x velocity of the ball
   */
  float get_velocity_x() const;

  /**
   * @brief Get the current y velocity of the ball.
   * 
   * @return float The y velocity of the ball
   */
  float get_velocity_y() const;

  /**
   * @brief Set the x velocity of the ball.
   * 
   * @param vx The new x velocity
   */
  void set_velocity_x(float vx);

  /**
   * @brief Set the y velocity of the ball.
   * 
   * @param vy The new y velocity
   */
  void set_velocity_y(float vy);

 private:
  // Ball properties
  float x_;          ///< Current x position
  float y_;          ///< Current y position
  float velocity_x_; ///< Velocity in x direction
  float velocity_y_; ///< Velocity in y direction
};

#endif  // INCLUDE_BALL_H_