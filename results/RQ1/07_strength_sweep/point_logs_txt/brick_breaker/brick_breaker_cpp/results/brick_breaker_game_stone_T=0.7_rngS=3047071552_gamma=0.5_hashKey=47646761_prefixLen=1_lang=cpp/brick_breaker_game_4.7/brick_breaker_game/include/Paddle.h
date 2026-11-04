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
 * @brief Represents the paddle entity in the game.
 * 
 * This class handles the paddle's position and movement within the game.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position.
   */
  Paddle();

  /**
   * @brief Move the paddle horizontally.
   * 
   * @param delta The amount to move the paddle by.
   * @return true if the paddle was moved successfully.
   * @return false if there was an error during movement.
   */
  bool move(int delta);

  /**
   * @brief Get the current X position of the paddle.
   * 
   * @return int The X coordinate of the paddle.
   */
  int getPositionX() const;

  /**
   * @brief Set the position of the paddle.
   * 
   * @param x The new X coordinate.
   */
  void setPosition(int x);

 private:
  int x_;  ///< Current X position of the paddle.
};

#endif  // INCLUDE_PADDLE_H_