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
 * @brief Represents the paddle in the Pong game
 * 
 * This class encapsulates the properties and behavior of the game paddle,
 * including its position and movement logic.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position
   */
  Paddle();

  /**
   * @brief Destroy the Paddle object
   */
  ~Paddle();

  /**
   * @brief Move the paddle based on input
   * 
   * Updates the paddle's position based on movement commands.
   * This method should be called each frame to respond to user input.
   * 
   * @return std::string Status message indicating movement result
   */
  std::string move();

  /**
   * @brief Set the paddle's position
   * 
   * @param x X coordinate of the paddle's position
   * @param y Y coordinate of the paddle's position
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the paddle's current X position
   * 
   * @return int X coordinate of the paddle's position
   */
  int getX() const;

  /**
   * @brief Get the paddle's current Y position
   * 
   * @return int Y coordinate of the paddle's position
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
  int x_;      ///< Current X position
  int y_;      ///< Current Y position
  int width_;  ///< Width of the paddle
  int height_; ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_