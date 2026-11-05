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

/**
 * @brief Ball class represents the game ball entity.
 * 
 * This class encapsulates the properties and behaviors of the ball in the Pong game,
 * including its position, velocity, and movement logic.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position and velocity.
   * 
   * Initializes the ball at position (0, 0) with velocity (0, 0).
   */
  Ball();

  /**
   * @brief Destroy the Ball object.
   */
  ~Ball();

  /**
   * @brief Get the current x-coordinate of the ball.
   * 
   * @return int The x-coordinate of the ball's position.
   */
  int getX() const;

  /**
   * @brief Get the current y-coordinate of the ball.
   * 
   * @return int The y-coordinate of the ball's position.
   */
  int getY() const;

  /**
   * @brief Set the position of the ball.
   * 
   * @param x The new x-coordinate.
   * @param y The new y-coordinate.
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the current x-velocity of the ball.
   * 
   * @return int The x-component of the ball's velocity.
   */
  int getVelocityX() const;

  /**
   * @brief Get the current y-velocity of the ball.
   * 
   * @return int The y-component of the ball's velocity.
   */
  int getVelocityY() const;

  /**
   * @brief Set the velocity of the ball.
   * 
   * @param vx The new x-velocity.
   * @param vy The new y-velocity.
   */
  void setVelocity(int vx, int vy);

  /**
   * @brief Move the ball according to its current velocity.
   * 
   * Updates the ball's position based on its current velocity.
   */
  void move();

 private:
  int x_;      ///< Current x-coordinate of the ball
  int y_;      ///< Current y-coordinate of the ball
  int vx_;     ///< Current x-velocity of the ball
  int vy_;     ///< Current y-velocity of the ball
};

#endif  // INCLUDE_BALL_H_