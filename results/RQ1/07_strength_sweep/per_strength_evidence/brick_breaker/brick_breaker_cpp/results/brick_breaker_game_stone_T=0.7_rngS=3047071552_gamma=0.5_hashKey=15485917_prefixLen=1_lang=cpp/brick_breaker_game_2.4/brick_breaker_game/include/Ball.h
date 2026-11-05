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
 * @brief Represents the ball in the Pong game.
 * 
 * This class handles the ball's position, velocity, and movement logic.
 */
class Ball {
 public:
  /**
   * @brief Constructs a new Ball object with default position and velocity.
   */
  Ball();

  /**
   * @brief Sets the position of the ball.
   * 
   * @param x The x-coordinate of the ball's position.
   * @param y The y-coordinate of the ball's position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Sets the velocity of the ball.
   * 
   * @param dx The change in x-coordinate per move.
   * @param dy The change in y-coordinate per move.
   */
  void setVelocity(int dx, int dy);

  /**
   * @brief Moves the ball according to its current velocity.
   * 
   * Updates the ball's position based on its velocity.
   */
  void move();

  /**
   * @brief Gets the current x-coordinate of the ball.
   * 
   * @return int The x-coordinate of the ball.
   */
  int getX() const;

  /**
   * @brief Gets the current y-coordinate of the ball.
   * 
   * @return int The y-coordinate of the ball.
   */
  int getY() const;

 private:
  // Ball properties
  int x_;      ///< Current x-coordinate of the ball
  int y_;      ///< Current y-coordinate of the ball
  int dx_;     ///< Velocity in x-direction
  int dy_;     ///< Velocity in y-direction
};

#endif  // INCLUDE_BALL_H_