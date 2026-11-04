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
 * This class encapsulates the properties and behaviors of the ball,
 * including its position and movement.
 */
class Ball {
 public:
  /**
   * @brief Constructs a new Ball object with default position.
   */
  Ball();

  /**
   * @brief Moves the ball according to its current velocity.
   * 
   * This method updates the ball's position based on its internal velocity.
   */
  void move();

  /**
   * @brief Sets the position of the ball.
   * 
   * @param x The x-coordinate of the ball's position.
   * @param y The y-coordinate of the ball's position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the current x-coordinate of the ball's position.
   * 
   * @return The x-coordinate of the ball's position.
   */
  int getPositionX() const;

  /**
   * @brief Gets the current y-coordinate of the ball's position.
   * 
   * @return The y-coordinate of the ball's position.
   */
  int getPositionY() const;

 private:
  int x_; /**< The x-coordinate of the ball's position */
  int y_; /**< The y-coordinate of the ball's position */
  int dx_; /**< The change in x-coordinate per move */
  int dy_; /**< The change in y-coordinate per move */
};

#endif  // INCLUDE_BALL_H_