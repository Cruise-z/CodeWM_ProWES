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
 * This class handles the paddle's position and movement.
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
   * @param delta_x Change in x position.
   * @return std::pair<float, float> New position of the paddle.
   */
  std::pair<float, float> move(float delta_x);

  /**
   * @brief Get the current position of the paddle.
   * @return std::pair<float, float> Current position of the paddle.
   */
  std::pair<float, float> getPosition() const;

  /**
   * @brief Set the position of the paddle.
   * @param x X coordinate of the new position.
   * @param y Y coordinate of the new position.
   */
  void setPosition(float x, float y);

 private:
  // Paddle position
  std::pair<float, float> position_;
  
  // Paddle width
  static constexpr float kWidth = 100.0f;
  
  // Paddle height
  static constexpr float kHeight = 20.0f;
};

#endif  // INCLUDE_PADDLE_H_