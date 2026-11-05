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
 * This class encapsulates the state and behavior of the game ball,
 * including its position and movement.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position.
   */
  Ball();

  /**
   * @brief Set the position of the ball.
   * 
   * @param x The x-coordinate of the ball's position.
   * @param y The y-coordinate of the ball's position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the x-coordinate of the ball's position.
   * 
   * @return int The x-coordinate.
   */
  int getPositionX() const;

  /**
   * @brief Get the y-coordinate of the ball's position.
   * 
   * @return int The y-coordinate.
   */
  int getPositionY() const;

  /**
   * @brief Move the ball according to its current velocity.
   * 
   * @return bool True if the ball moved successfully, false otherwise.
   */
  bool move();

 private:
  int x_;  ///< The x-coordinate of the ball's position.
  int y_;  ///< The y-coordinate of the ball's position.
};

#endif  // INCLUDE_BALL_H_