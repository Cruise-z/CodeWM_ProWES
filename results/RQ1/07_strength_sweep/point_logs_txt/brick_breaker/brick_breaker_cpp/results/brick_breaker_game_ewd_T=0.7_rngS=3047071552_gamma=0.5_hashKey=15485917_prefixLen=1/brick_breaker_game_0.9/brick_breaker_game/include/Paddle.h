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

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

/**
 * @brief Represents the player's paddle in the game.
 *        Handles paddle position and movement logic.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position (0, 0).
   */
  Paddle();

  /**
   * @brief Move the paddle according to its current velocity.
   * 
   * @return true if movement was successful
   * @return false if movement failed
   */
  bool move();

  /**
   * @brief Get the current X position of the paddle.
   * 
   * @return int The X coordinate of the paddle
   */
  int getPositionX() const;

  /**
   * @brief Get the current Y position of the paddle.
   * 
   * @return int The Y coordinate of the paddle
   */
  int getPositionY() const;

  /**
   * @brief Set the position of the paddle.
   * 
   * @param x The new X coordinate
   * @param y The new Y coordinate
   */
  void setPosition(int x, int y);

 private:
  int x_;  ///< Current X position of the paddle
  int y_;  ///< Current Y position of the paddle
};

#endif  // INCLUDE_PADDLE_H_