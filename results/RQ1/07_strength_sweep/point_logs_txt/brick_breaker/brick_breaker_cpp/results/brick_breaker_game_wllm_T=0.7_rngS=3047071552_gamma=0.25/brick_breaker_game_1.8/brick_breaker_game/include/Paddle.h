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

#include <string>

/**
 * @brief Represents the paddle in the Pong game.
 *        Handles paddle position and movement.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position.
   */
  Paddle();

  /**
   * @brief Destroy the Paddle object
   */
  ~Paddle();

  /**
   * @brief Move the paddle based on input.
   * 
   * @return std::string Status message
   */
  std::string move();

  /**
   * @brief Set the position of the paddle.
   * 
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the current X position of the paddle.
   * 
   * @return int X position
   */
  int getX() const;

  /**
   * @brief Get the current Y position of the paddle.
   * 
   * @return int Y position
   */
  int getY() const;

  /**
   * @brief Get the width of the paddle.
   * 
   * @return int Width
   */
  int getWidth() const;

  /**
   * @brief Get the height of the paddle.
   * 
   * @return int Height
   */
  int getHeight() const;

 private:
  // Paddle position
  int x_;
  int y_;
  
  // Paddle dimensions
  static constexpr int kWidth = 100;
  static constexpr int kHeight = 20;
};

#endif  // INCLUDE_PADDLE_H_