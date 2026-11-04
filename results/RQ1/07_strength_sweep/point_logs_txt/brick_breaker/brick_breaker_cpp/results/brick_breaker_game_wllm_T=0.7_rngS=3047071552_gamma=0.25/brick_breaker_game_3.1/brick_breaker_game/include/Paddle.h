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
 * @brief Paddle entity class representing the player's paddle
 * 
 * This class encapsulates the properties and behavior of the paddle in the game.
 * It handles the paddle's position, movement logic, and boundary constraints.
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
   * @brief Move the paddle left
   * 
   * This method updates the paddle's position to move it leftward.
   * It ensures the paddle doesn't move outside the game boundaries.
   * 
   * @return std::string Status message indicating movement result
   */
  std::string move_left();

  /**
   * @brief Move the paddle right
   * 
   * This method updates the paddle's position to move it rightward.
   * It ensures the paddle doesn't move outside the game boundaries.
   * 
   * @return std::string Status message indicating movement result
   */
  std::string move_right();

  /**
   * @brief Get the current x position of the paddle
   * 
   * @return float Current x coordinate
   */
  float get_x() const;

  /**
   * @brief Get the current y position of the paddle
   * 
   * @return float Current y coordinate
   */
  float get_y() const;

  /**
   * @brief Get the width of the paddle
   * 
   * @return float Paddle width
   */
  float get_width() const;

  /**
   * @brief Get the height of the paddle
   * 
   * @return float Paddle height
   */
  float get_height() const;

  /**
   * @brief Set the paddle's position
   * 
   * @param x New x coordinate
   * @param y New y coordinate
   */
  void set_position(float x, float y);

 private:
  // Paddle properties
  float x_;           ///< Current x position
  float y_;           ///< Current y position
  float width_;       ///< Paddle width
  float height_;      ///< Paddle height
  float speed_;       ///< Movement speed
};

#endif  // INCLUDE_PADDLE_H_