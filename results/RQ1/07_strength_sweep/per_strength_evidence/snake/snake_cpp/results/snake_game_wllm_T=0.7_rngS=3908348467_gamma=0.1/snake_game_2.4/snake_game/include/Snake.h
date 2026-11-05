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

#ifndef INCLUDE_SNAKE_H_
#define INCLUDE_SNAKE_H_

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * The snake consists of a series of segments and can move and grow.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance with an initial position.
   * @param initial_position The starting position of the snake's head.
   */
  explicit Snake(std::pair<int, int> initial_position);

  /**
   * @brief Moves the snake in the specified direction.
   * @param direction The direction to move ('U', 'D', 'L', 'R').
   */
  void move(char direction);

  /**
   * @brief Makes the snake grow by adding a new segment at the tail.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * @return The position of the snake's head as (x, y).
   */
  std::pair<int, int> get_head_position() const;

  /**
   * @brief Gets all positions of the snake segments.
   * @return A vector containing all segment positions.
   */
  std::vector<std::pair<int, int>> get_positions() const;

 private:
  // Snake body segments stored as (x, y) coordinates
  std::vector<std::pair<int, int>> segments_;
};

#endif  // INCLUDE_SNAKE_H_