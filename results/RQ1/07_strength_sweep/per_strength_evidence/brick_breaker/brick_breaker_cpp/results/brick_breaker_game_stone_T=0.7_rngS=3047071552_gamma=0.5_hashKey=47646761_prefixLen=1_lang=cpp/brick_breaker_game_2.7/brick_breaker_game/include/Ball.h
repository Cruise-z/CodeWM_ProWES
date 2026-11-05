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
 * 
 * This class handles the ball's position and movement within the game.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position.
   */
  Ball();

  /**
   * @brief Move the ball according to its current velocity.
   * 
   * @return true if the ball moved successfully.
   * @return false if there was an error during movement.
   */
  bool move();

  /**
   * @brief Get the current X position of the ball.
   * 
   * @return float The X coordinate of the ball.
   */
  float getPositionX() const;

  /**
   * @brief Get the current Y position of the ball.
   * 
   * @return float The Y coordinate of the ball.
   */
  float getPositionY() const;

  /**
   * @brief Set the position of the ball.
   * 
   * @param x The new X coordinate.
   * @param y The new Y coordinate.
   */
  void setPosition(float x, float y);

 private:
  float x_;  ///< The X coordinate of the ball.
  float y_;  ///< The Y coordinate of the ball.
};

#endif  // INCLUDE_BALL_H_