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
 * @brief Represents the ball in the Pong game
 * 
 * This class encapsulates the properties and behavior of the game ball,
 * including its position, velocity, and movement logic.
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
   * @brief Move the ball based on its current velocity
   * 
   * Updates the ball's position according to its velocity vector.
   * This method should be called each frame to animate the ball.
   * 
   * @return std::string Status message indicating movement result
   */
  std::string move();

  /**
   * @brief Set the ball's position
   * 
   * @param x X coordinate of the ball's position
   * @param y Y coordinate of the ball's position
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the ball's current X position
   * 
   * @return int X coordinate of the ball's position
   */
  int getX() const;

  /**
   * @brief Get the ball's current Y position
   * 
   * @return int Y coordinate of the ball's position
   */
  int getY() const;

  /**
   * @brief Set the ball's velocity
   * 
   * @param dx Change in X position per frame
   * @param dy Change in Y position per frame
   */
  void setVelocity(int dx, int dy);

  /**
   * @brief Get the ball's current velocity in X direction
   * 
   * @return int Velocity in X direction
   */
  int getDX() const;

  /**
   * @brief Get the ball's current velocity in Y direction
   * 
   * @return int Velocity in Y direction
   */
  int getDY() const;

 private:
  // Ball properties
  int x_;      ///< Current X position
  int y_;      ///< Current Y position
  int dx_;     ///< Velocity in X direction
  int dy_;     ///< Velocity in Y direction
};

#endif  // INCLUDE_BALL_H_