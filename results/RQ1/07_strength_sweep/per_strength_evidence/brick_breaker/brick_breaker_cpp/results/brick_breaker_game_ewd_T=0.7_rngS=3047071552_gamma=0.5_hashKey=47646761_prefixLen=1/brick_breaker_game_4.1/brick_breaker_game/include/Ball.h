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

#ifndef INCLUDE_BALL_H_
#define INCLUDE_BALL_H_

#include <utility>

/**
 * @brief Represents the ball in the Pong game.
 * This class handles the ball's position and movement.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object with default position (0, 0).
   */
  Ball();

  /**
   * @brief Destroy the Ball object.
   */
  ~Ball();

  /**
   * @brief Move the ball according to its current velocity.
   * @return std::pair<float, float> New position of the ball.
   */
  std::pair<float, float> move();

  /**
   * @brief Get the current position of the ball.
   * @return std::pair<float, float> Current position of the ball.
   */
  std::pair<float, float> getPosition() const;

  /**
   * @brief Set the position of the ball.
   * @param x X coordinate of the new position.
   * @param y Y coordinate of the new position.
   */
  void setPosition(float x, float y);

 private:
  // Ball position
  std::pair<float, float> position_;
  
  // Ball velocity
  std::pair<float, float> velocity_;
};

#endif  // INCLUDE_BALL_H_