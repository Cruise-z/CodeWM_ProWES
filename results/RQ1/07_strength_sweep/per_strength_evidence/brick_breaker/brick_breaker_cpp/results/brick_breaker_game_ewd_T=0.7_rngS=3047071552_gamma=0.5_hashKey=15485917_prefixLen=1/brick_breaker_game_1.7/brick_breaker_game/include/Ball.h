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
 * @brief Represents the ball in the game
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position and velocity
   */
  Ball();

  /**
   * @brief Set the position of the ball
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Set the velocity of the ball
   * @param dx Change in x position per move
   * @param dy Change in y position per move
   */
  void setVelocity(int dx, int dy);

  /**
   * @brief Move the ball according to its velocity
   */
  void move();

  /**
   * @brief Get the current X position of the ball
   * @return int X coordinate
   */
  int getX() const;

  /**
   * @brief Get the current Y position of the ball
   * @return int Y coordinate
   */
  int getY() const;

 private:
  int x_;      ///< Current X position
  int y_;      ///< Current Y position
  int dx_;     ///< Velocity in X direction
  int dy_;     ///< Velocity in Y direction
};

#endif  // INCLUDE_BALL_H_