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
 * @brief Paddle entity class
 * 
 * This class represents the paddle in the game, handling its position,
 * movement, and related properties.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object
   */
  Paddle();

  /**
   * @brief Destroy the Paddle object
   */
  ~Paddle();

  /**
   * @brief Move the paddle left
   * 
   * This method updates the paddle's position to move it leftward
   * within game boundaries.
   * 
   * @return std::string Status message indicating movement result
   */
  std::string moveLeft();

  /**
   * @brief Move the paddle right
   * 
   * This method updates the paddle's position to move it rightward
   * within game boundaries.
   * 
   * @return std::string Status message indicating movement result
   */
  std::string moveRight();

  /**
   * @brief Set the paddle's position
   * 
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the paddle's current X position
   * 
   * @return int X coordinate
   */
  int getX() const;

  /**
   * @brief Get the paddle's current Y position
   * 
   * @return int Y coordinate
   */
  int getY() const;

  /**
   * @brief Get the paddle's width
   * 
   * @return int Width of the paddle
   */
  int getWidth() const;

  /**
   * @brief Get the paddle's height
   * 
   * @return int Height of the paddle
   */
  int getHeight() const;

 private:
  // Paddle properties
  int x_;
  int y_;
  int width_;
  int height_;
};

#endif  // INCLUDE_PADDLE_H_