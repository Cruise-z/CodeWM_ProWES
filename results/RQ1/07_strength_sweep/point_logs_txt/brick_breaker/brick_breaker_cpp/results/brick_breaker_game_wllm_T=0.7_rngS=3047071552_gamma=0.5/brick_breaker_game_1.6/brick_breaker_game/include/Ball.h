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
   * Updates the ball's position based on its velocity vector.
   */
  void move();

  /**
   * @brief Sets the ball's position.
   * 
   * @param x The new x-coordinate of the ball.
   * @param y The new y-coordinate of the ball.
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the ball's current x-coordinate.
   * 
   * @return The x-coordinate of the ball.
   */
  int getPositionX() const;

  /**
   * @brief Gets the ball's current y-coordinate.
   * 
   * @return The y-coordinate of the ball.
   */
  int getPositionY() const;

 private:
  int x_;      /**< The x-coordinate of the ball's position */
  int y_;      /**< The y-coordinate of the ball's position */
  int vel_x_;  /**< The horizontal velocity of the ball */
  int vel_y_;  /**< The vertical velocity of the ball */
};

#endif  // INCLUDE_BALL_H_