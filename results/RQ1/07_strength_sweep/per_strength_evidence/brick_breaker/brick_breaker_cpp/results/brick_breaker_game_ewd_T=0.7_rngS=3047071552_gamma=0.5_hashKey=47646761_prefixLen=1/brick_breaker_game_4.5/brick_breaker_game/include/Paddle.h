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
 * @brief Represents the paddle in the Pong game.
 * This class handles the paddle's position, movement, and related properties.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position (0, 0).
   */
  Paddle();

  /**
   * @brief Destroy the Paddle object.
   */
  ~Paddle();

  /**
   * @brief Move the paddle horizontally.
   * @param delta_x The amount to move the paddle along the x-axis.
   * @return std::string Status message indicating the result of the move operation.
   */
  std::string move(float delta_x);

  /**
   * @brief Get the current position of the paddle.
   * @return std::pair<float, float> The (x, y) coordinates of the paddle.
   */
  std::pair<float, float> getPosition() const;

  /**
   * @brief Set the position of the paddle.
   * @param x The new x-coordinate.
   * @param y The new y-coordinate.
   */
  void setPosition(float x, float y);

 private:
  // Paddle properties
  std::pair<float, float> position_;
  float width_;
  float height_;
};

#endif  // INCLUDE_PADDLE_H_