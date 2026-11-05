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
   * @param delta The amount to move the paddle (positive = right, negative = left).
   * @return true if the paddle moved successfully.
   * @return false if there was an error during movement.
   */
  bool move(float delta);

  /**
   * @brief Get the current X position of the paddle.
   * 
   * @return float The X coordinate of the paddle.
   */
  float getPositionX() const;

  /**
   * @brief Get the current Y position of the paddle.
   * 
   * @return float The Y coordinate of the paddle.
   */
  float getPositionY() const;

  /**
   * @brief Set the position of the paddle.
   * 
   * @param x The new X coordinate.
   * @param y The new Y coordinate.
   */
  void setPosition(float x, float y);

 private:
  float x_;  ///< The X coordinate of the paddle.
  float y_;  ///< The Y coordinate of the paddle.
};

#endif  // INCLUDE_PADDLE_H_