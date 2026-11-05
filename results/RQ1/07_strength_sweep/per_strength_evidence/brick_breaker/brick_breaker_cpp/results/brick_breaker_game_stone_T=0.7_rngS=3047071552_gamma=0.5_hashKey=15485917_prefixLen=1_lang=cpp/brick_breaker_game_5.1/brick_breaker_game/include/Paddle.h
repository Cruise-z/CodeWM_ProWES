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

#include <utility>

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position, size, and movement logic.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default properties
   * 
   * Initializes the paddle with default position (0, 0), width (100), and height (10)
   */
  Paddle();

  /**
   * @brief Move the paddle to the left
   * 
   * Updates the paddle's x position to move it leftward.
   * This method should be called when the player wants to move the paddle left.
   */
  void move_left();

  /**
   * @brief Move the paddle to the right
   * 
   * Updates the paddle's x position to move it rightward.
   * This method should be called when the player wants to move the paddle right.
   */
  void move_right();

  /**
   * @brief Get the current x position of the paddle
   * 
   * @return int The x coordinate of the paddle's position
   */
  int get_x() const;

  /**
   * @brief Get the current y position of the paddle
   * 
   * @return int The y coordinate of the paddle's position
   */
  int get_y() const;

  /**
   * @brief Get the width of the paddle
   * 
   * @return int The width of the paddle
   */
  int get_width() const;

  /**
   * @brief Get the height of the paddle
   * 
   * @return int The height of the paddle
   */
  int get_height() const;

  /**
   * @brief Set the paddle's position
   * 
   * @param x The new x coordinate
   * @param y The new y coordinate
   */
  void set_position(int x, int y);

 private:
  std::pair<int, int> position_;  ///< Current position (x, y)
  int width_;                     ///< Width of the paddle
  int height_;                    ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_