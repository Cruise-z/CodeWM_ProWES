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
 * This class handles the ball's position, movement, and related properties
 * within the game environment.
 */
class Ball {
 private:
  std::pair<float, float> position_;  ///< Current position of the ball (x, y)
  std::pair<float, float> velocity_;  ///< Movement velocity of the ball (dx, dy)

 public:
  /**
   * @brief Construct a new Ball object with default position and velocity
   * 
   * Initializes the ball at position (0, 0) with zero velocity
   */
  Ball();

  /**
   * @brief Destroy the Ball object
   * 
   * Default destructor
   */
  ~Ball() = default;

  /**
   * @brief Get the current position of the ball
   * 
   * @return std::pair<float, float> Position as (x, y) coordinates
   */
  std::pair<float, float> getPosition() const;

  /**
   * @brief Set the position of the ball
   * 
   * @param x New x coordinate
   * @param y New y coordinate
   */
  void setPosition(float x, float y);

  /**
   * @brief Get the current velocity of the ball
   * 
   * @return std::pair<float, float> Velocity as (dx, dy) components
   */
  std::pair<float, float> getVelocity() const;

  /**
   * @brief Set the velocity of the ball
   * 
   * @param dx Change in x position per update
   * @param dy Change in y position per update
   */
  void setVelocity(float dx, float dy);

  /**
   * @brief Move the ball according to its current velocity
   * 
   * Updates the ball's position based on its velocity
   * 
   * @return true if movement was successful
   * @return false if movement failed
   */
  bool move();
};

#endif  // INCLUDE_BALL_H_