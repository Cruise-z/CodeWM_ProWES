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
 * @brief Represents the ball in the game.
 *        Handles ball position and movement.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position (0, 0).
   */
  Ball();

  /**
   * @brief Set the position of the ball.
   * 
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(float x, float y);

  /**
   * @brief Get the current X position of the ball.
   * 
   * @return float X coordinate
   */
  float getPositionX() const;

  /**
   * @brief Get the current Y position of the ball.
   * 
   * @return float Y coordinate
   */
  float getPositionY() const;

  /**
   * @brief Move the ball according to its current velocity.
   * 
   * @return bool True if movement was successful
   */
  bool move();

 private:
  float x_; ///< X coordinate of the ball
  float y_; ///< Y coordinate of the ball
  float velocity_x_; ///< Horizontal velocity of the ball
  float velocity_y_; ///< Vertical velocity of the ball
};

#endif  // INCLUDE_BALL_H_