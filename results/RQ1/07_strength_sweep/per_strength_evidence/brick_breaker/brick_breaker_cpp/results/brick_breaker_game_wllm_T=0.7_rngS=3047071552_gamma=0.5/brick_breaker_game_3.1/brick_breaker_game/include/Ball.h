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
  void setPosition(float x, float y);

  /**
   * @brief Gets the current position of the ball.
   * 
   * @param x Pointer to store the x-coordinate.
   * @param y Pointer to store the y-coordinate.
   */
  void getPosition(float* x, float* y) const;

  /**
   * @brief Sets the velocity of the ball.
   * 
   * @param dx The change in x-coordinate per frame.
   * @param dy The change in y-coordinate per frame.
   */
  void setVelocity(float dx, float dy);

  /**
   * @brief Gets the current velocity of the ball.
   * 
   * @param dx Pointer to store the change in x-coordinate per frame.
   * @param dy Pointer to store the change in y-coordinate per frame.
   */
  void getVelocity(float* dx, float* dy) const;

  /**
   * @brief Updates the ball's position based on its velocity.
   */
  void move();

 private:
  float x_;      /**< The x-coordinate of the ball's position. */
  float y_;      /**< The y-coordinate of the ball's position. */
  float dx_;     /**< The change in x-coordinate per frame. */
  float dy_;     /**< The change in y-coordinate per frame. */
};

#endif  // INCLUDE_BALL_H_