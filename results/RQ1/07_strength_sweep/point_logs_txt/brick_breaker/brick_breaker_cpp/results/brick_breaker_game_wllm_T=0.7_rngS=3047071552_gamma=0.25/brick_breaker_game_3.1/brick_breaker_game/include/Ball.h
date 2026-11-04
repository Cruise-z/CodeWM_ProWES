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
 * @brief Ball entity class representing the game ball
 * 
 * This class encapsulates the properties and behavior of the ball in the game.
 * It handles the ball's position, velocity, and movement logic.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position and velocity
   */
  Ball();

  /**
   * @brief Destroy the Ball object
   */
  ~Ball();

  /**
   * @brief Move the ball according to its current velocity
   * 
   * This method updates the ball's position based on its velocity vector.
   * It simulates the ball's movement in the game world.
   * 
   * @return std::string Status message indicating movement result
   */
  std::string move();

  /**
   * @brief Get the current x position of the ball
   * 
   * @return float Current x coordinate
   */
  float get_x() const;

  /**
   * @brief Get the current y position of the ball
   * 
   * @return float Current y coordinate
   */
  float get_y() const;

  /**
   * @brief Get the current x velocity of the ball
   * 
   * @return float Current x velocity
   */
  float get_velocity_x() const;

  /**
   * @brief Get the current y velocity of the ball
   * 
   * @return float Current y velocity
   */
  float get_velocity_y() const;

  /**
   * @brief Set the ball's position
   * 
   * @param x New x coordinate
   * @param y New y coordinate
   */
  void set_position(float x, float y);

  /**
   * @brief Set the ball's velocity
   * 
   * @param vx New x velocity
   * @param vy New y velocity
   */
  void set_velocity(float vx, float vy);

  /**
   * @brief Reverse the ball's horizontal velocity (bounce off walls)
   */
  void reverse_horizontal_velocity();

  /**
   * @brief Reverse the ball's vertical velocity (bounce off walls/paddle)
   */
  void reverse_vertical_velocity();

 private:
  // Ball properties
  float x_;          ///< Current x position
  float y_;          ///< Current y position
  float velocity_x_; ///< Horizontal velocity
  float velocity_y_; ///< Vertical velocity
};

#endif  // INCLUDE_BALL_H_