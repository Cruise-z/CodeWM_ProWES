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
 * 
 * The Snake class manages the snake's position, movement, and growth behavior.
 * It provides methods to move the snake and grow its body when consuming food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance with default starting position.
   * 
   * Initializes the snake with a default body consisting of a single segment
   * at the center of the game map.
   */
  Snake();

  /**
   * @brief Moves the snake one step in the current direction.
   * 
   * Updates the snake's body position by adding a new head segment in the
   * current direction and removing the tail segment.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method should be called when the snake consumes food to increase
   * its length.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return A pair representing the x and y coordinates of the snake's head.
   */
  std::pair<int, int> get_head_position() const;

  /**
   * @brief Gets the current positions of all segments of the snake.
   * 
   * @return A vector of pairs representing the x and y coordinates of each segment.
   */
  std::vector<std::pair<int, int>> get_body_positions() const;

 private:
  // Snake body segments stored as (x, y) coordinates
  std::vector<std::pair<int, int>> body_;
  
  // Current direction of movement (1, 0) = right, (-1, 0) = left, (0, 1) = up, (0, -1) = down
  std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_