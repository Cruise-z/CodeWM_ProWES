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
 * This class encapsulates the paddle's position, size, and movement behavior.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position and size.
   */
  Paddle();

  /**
   * @brief Destroy the Paddle object.
   */
  ~Paddle();

  /**
   * @brief Move the paddle based on input.
   * 
   * @return std::string Status message of the paddle movement
   */
  std::string move();

  /**
   * @brief Get the current x position of the paddle.
   * 
   * @return float The x coordinate of the paddle
   */
  float get_x() const;

  /**
   * @brief Get the current y position of the paddle.
   * 
   * @return float The y coordinate of the paddle
   */
  float get_y() const;

  /**
   * @brief Set the x position of the paddle.
   * 
   * @param x The new x coordinate
   */
  void set_x(float x);

  /**
   * @brief Set the y position of the paddle.
   * 
   * @param y The new y coordinate
   */
  void set_y(float y);

  /**
   * @brief Get the width of the paddle.
   * 
   * @return float The width of the paddle
   */
  float get_width() const;

  /**
   * @brief Get the height of the paddle.
   * 
   * @return float The height of the paddle
   */
  float get_height() const;

 private:
  // Paddle properties
  float x_;      ///< Current x position
  float y_;      ///< Current y position
  float width_;  ///< Width of the paddle
  float height_; ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_