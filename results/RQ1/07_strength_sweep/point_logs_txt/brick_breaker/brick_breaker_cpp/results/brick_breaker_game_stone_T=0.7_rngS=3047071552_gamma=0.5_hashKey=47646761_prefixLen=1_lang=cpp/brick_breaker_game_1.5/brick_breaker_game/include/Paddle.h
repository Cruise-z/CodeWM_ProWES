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
 * @brief Represents the player paddle in the game
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object
   */
  Paddle();

  /**
   * @brief Move the paddle to the left
   */
  void moveLeft();

  /**
   * @brief Move the paddle to the right
   */
  void moveRight();

  /**
   * @brief Get the x position of the paddle
   * 
   * @return int The x position
   */
  int getPositionX() const;

  /**
   * @brief Get the y position of the paddle
   * 
   * @return int The y position
   */
  int getPositionY() const;

  /**
   * @brief Set the position of the paddle
   * 
   * @param x The x coordinate
   * @param y The y coordinate
   */
  void setPosition(int x, int y);

 private:
  int x_;     ///< The x position of the paddle
  int y_;     ///< The y position of the paddle
  int dx_;    ///< The change in x position per move
  int dy_;    ///< The change in y position per move
};

#endif  // INCLUDE_PADDLE_H_