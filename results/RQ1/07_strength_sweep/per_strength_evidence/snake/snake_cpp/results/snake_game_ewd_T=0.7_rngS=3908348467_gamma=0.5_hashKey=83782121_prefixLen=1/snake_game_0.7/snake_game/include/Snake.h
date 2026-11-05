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
 * The Snake class manages the snake's position, growth, and movement.
 * It provides methods for moving the snake and growing its body when it
 * consumes food.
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
   * Updates the snake's position based on its current direction.
   * The tail segment is removed, and a new head segment is added
   * in the direction of movement.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment to its head.
   * 
   * This method should be called when the snake consumes food.
   * The snake's length increases by one segment.
   */
  void Grow();

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake.
   */
  size_t GetLength() const;

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return std::vector<int> The x,y coordinates of the snake's head.
   */
  std::vector<int> GetHeadPosition() const;

 private:
  // Snake body segments represented as [x, y] coordinates
  std::vector<std::vector<int>> body_;
  
  // Current direction of movement (0: up, 1: right, 2: down, 3: left)
  int direction_;
};

#endif  // INCLUDE_SNAKE_H_