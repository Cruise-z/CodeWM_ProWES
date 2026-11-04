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
 * @brief Represents the player's paddle in the game
 * 
 * This class manages the paddle's position and movement logic.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position
   */
  Paddle();

  /**
   * @brief Move the paddle to a new position
   * 
   * Updates the paddle's position to the specified coordinates.
   * 
   * @param x New X coordinate of the paddle's position
   * @param y New Y coordinate of the paddle's position
   * @return std::string Status message indicating successful movement
   */
  std::string move(int x, int y);

  /**
   * @brief Get the paddle's current X position
   * 
   * @return int Current X position
   */
  int get_x() const;

  /**
   * @brief Get the paddle's current Y position
   * 
   * @return int Current Y position
   */
  int get_y() const;

 private:
  int x_;  ///< Current X position of the paddle
  int y_;  ///< Current Y position of the paddle
};

#endif  // INCLUDE_PADDLE_H_