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
 * @brief Represents the player paddle in the game.
 *        Handles paddle position and movement.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position (0, 0).
   */
  Paddle();

  /**
   * @brief Set the position of the paddle.
   * 
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(float x, float y);

  /**
   * @brief Get the current X position of the paddle.
   * 
   * @return float X coordinate
   */
  float getPositionX() const;

  /**
   * @brief Get the current Y position of the paddle.
   * 
   * @return float Y coordinate
   */
  float getPositionY() const;

  /**
   * @brief Move the paddle horizontally.
   * 
   * @param delta_x Change in X position
   * @return bool True if movement was successful
   */
  bool move(float delta_x);

 private:
  float x_; ///< X coordinate of the paddle
  float y_; ///< Y coordinate of the paddle
};

#endif  // INCLUDE_PADDLE_H_