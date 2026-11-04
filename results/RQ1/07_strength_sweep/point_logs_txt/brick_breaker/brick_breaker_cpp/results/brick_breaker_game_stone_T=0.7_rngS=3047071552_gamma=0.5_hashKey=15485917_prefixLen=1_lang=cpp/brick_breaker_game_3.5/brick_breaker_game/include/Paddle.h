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
   * @brief Move the paddle to a new position.
   * @param x New X coordinate
   * @param y New Y coordinate
   * @return std::string indicating movement result
   */
  std::string move(int x, int y);

  /**
   * @brief Get the paddle's X position.
   * @return int X position
   */
  int get_x() const;

  /**
   * @brief Get the paddle's Y position.
   * @return int Y position
   */
  int get_y() const;

 private:
  int x_;  ///< X position of the paddle
  int y_;  ///< Y position of the paddle
};

#endif  // INCLUDE_PADDLE_H_