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
#include "Map.h"

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, movement, and growth.
 * It provides methods for moving the snake and growing its body.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's body positions based on its current direction.
   * The head moves forward while the tail follows.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment.
   * 
   * Increases the snake's length by one segment, typically called
   * when the snake consumes food.
   */
  void grow();

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake.
   */
  size_t get_length() const;

  /**
   * @brief Gets the position of the snake's head.
   * 
   * @return std::pair<int, int> The x and y coordinates of the head.
   */
  std::pair<int, int> get_head_position() const;

  /**
   * @brief Sets the direction of the snake's movement.
   * 
   * @param direction The new direction for the snake.
   */
  void set_direction(const std::pair<int, int>& direction);

 private:
  std::vector<std::pair<int, int>> body_;  ///< The segments of the snake's body
  std::pair<int, int> direction_;         ///< The current movement direction
  static constexpr int kDefaultLength = 1;///< Default initial length of the snake
};

#endif  // INCLUDE_SNAKE_H_