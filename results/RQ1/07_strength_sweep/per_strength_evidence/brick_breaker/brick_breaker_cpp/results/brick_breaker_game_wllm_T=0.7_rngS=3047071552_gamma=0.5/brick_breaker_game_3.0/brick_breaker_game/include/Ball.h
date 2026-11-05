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
 * @brief Represents the ball entity in the game.
 * 
 * This class encapsulates the ball's position, velocity, and movement behavior.
 */
class Ball {
 public:
  /**
   * @brief Constructs a new Ball object with default position and velocity.
   */
  Ball();

  /**
   * @brief Moves the ball according to its current velocity.
   * 
   * Updates the ball's position based on its velocity components.
   */
  void move();

  /**
   * @brief Gets the current x-coordinate of the ball.
   * 
   * @return int The x-coordinate of the ball's position.
   */
  int getX() const;

  /**
   * @brief Gets the current y-coordinate of the ball.
   * 
   * @return int The y-coordinate of the ball's position.
   */
  int getY() const;

  /**
   * @brief Sets the ball's position.
   * 
   * @param x The new x-coordinate.
   * @param y The new y-coordinate.
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the ball's horizontal velocity.
   * 
   * @return int The horizontal velocity component.
   */
  int getVelocityX() const;

  /**
   * @brief Gets the ball's vertical velocity.
   * 
   * @return int The vertical velocity component.
   */
  int getVelocityY() const;

  /**
   * @brief Sets the ball's velocity.
   * 
   * @param vx The new horizontal velocity.
   * @param vy The new vertical velocity.
   */
  void setVelocity(int vx, int vy);

 private:
  int x_;       /**< The x-coordinate of the ball's position */
  int y_;       /**< The y-coordinate of the ball's position */
  int vx_;      /**< The horizontal velocity component */
  int vy_;      /**< The vertical velocity component */
};

#endif  // INCLUDE_BALL_H_