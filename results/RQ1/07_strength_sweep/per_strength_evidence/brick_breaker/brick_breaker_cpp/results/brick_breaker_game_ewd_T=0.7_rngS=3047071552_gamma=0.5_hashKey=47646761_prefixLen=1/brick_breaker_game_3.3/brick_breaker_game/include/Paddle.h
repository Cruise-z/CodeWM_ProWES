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
 * @brief Represents the player paddle in the Pong game
 * 
 * This class handles the paddle's position, movement, and related properties
 * within the game environment.
 */
class Paddle {
 private:
  std::pair<float, float> position_;  ///< Current position of the paddle (x, y)
  float width_;                       ///< Width of the paddle
  float height_;                      ///< Height of the paddle

 public:
  /**
   * @brief Construct a new Paddle object with default size and position
   * 
   * Initializes the paddle at position (0, 0) with default dimensions
   */
  Paddle();

  /**
   * @brief Destroy the Paddle object
   * 
   * Default destructor
   */
  ~Paddle() = default;

  /**
   * @brief Get the current position of the paddle
   * 
   * @return std::pair<float, float> Position as (x, y) coordinates
   */
  std::pair<float, float> getPosition() const;

  /**
   * @brief Set the position of the paddle
   * 
   * @param x New x coordinate
   * @param y New y coordinate
   */
  void setPosition(float x, float y);

  /**
   * @brief Get the width of the paddle
   * 
   * @return float Width of the paddle
   */
  float getWidth() const;

  /**
   * @brief Get the height of the paddle
   * 
   * @return float Height of the paddle
   */
  float getHeight() const;

  /**
   * @brief Move the paddle horizontally
   * 
   * Updates the paddle's x position by the specified amount
   * 
   * @param delta_x Change in x position
   * @return true if movement was successful
   * @return false if movement failed
   */
  bool move(float delta_x);
};

#endif  // INCLUDE_PADDLE_H_