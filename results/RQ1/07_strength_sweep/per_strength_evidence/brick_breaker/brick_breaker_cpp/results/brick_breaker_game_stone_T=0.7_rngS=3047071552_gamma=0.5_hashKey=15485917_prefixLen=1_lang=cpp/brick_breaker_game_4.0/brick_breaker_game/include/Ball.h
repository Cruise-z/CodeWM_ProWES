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
 * @brief Represents the ball in the game
 * 
 * This class manages the ball's position, velocity, and movement logic.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position and velocity
   */
  Ball();

  /**
   * @brief Move the ball according to its current velocity
   * 
   * Updates the ball's position based on its velocity.
   * 
   * @return std::string Status message indicating successful movement
   */
  std::string move();

  /**
   * @brief Set the ball's position
   * 
   * @param x X coordinate of the ball's position
   * @param y Y coordinate of the ball's position
   */
  void set_position(int x, int y);

  /**
   * @brief Set the ball's velocity
   * 
   * @param dx Change in X position per move
   * @param dy Change in Y position per move
   */
  void set_velocity(int dx, int dy);

  /**
   * @brief Get the ball's current X position
   * 
   * @return int Current X position
   */
  int get_x() const;

  /**
   * @brief Get the ball's current Y position
   * 
   * @return int Current Y position
   */
  int get_y() const;

  /**
   * @brief Get the ball's X velocity
   * 
   * @return int Current X velocity
   */
  int get_dx() const;

  /**
   * @brief Get the ball's Y velocity
   * 
   * @return int Current Y velocity
   */
  int get_dy() const;

 private:
  int x_;      ///< Current X position of the ball
  int y_;      ///< Current Y position of the ball
  int dx_;     ///< Velocity in X direction
  int dy_;     ///< Velocity in Y direction
};

#endif  // INCLUDE_BALL_H_