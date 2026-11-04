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
 * The Snake class manages the snake's position, growth, and movement logic.
 * It maintains the snake's body segments and provides methods for moving
 * and growing the snake.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and size.
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's position by adding a new head segment and removing
   * the tail segment, unless the snake is growing.
   */
  void Move();

  /**
   * @brief Increases the snake's size by adding a new segment.
   * 
   * This method should be called when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Gets the current size of the snake.
   * 
   * @return size_t The number of segments in the snake.
   */
  size_t GetSize() const;

  /**
   * @brief Gets the position of the snake's head.
   * 
   * @return std::pair<int, int> The x and y coordinates of the head.
   */
  std::pair<int, int> GetHeadPosition() const;

  /**
   * @brief Gets all segments of the snake.
   * 
   * @return std::vector<std::pair<int, int>> Vector containing all segment positions.
   */
  std::vector<std::pair<int, int>> GetSegments() const;

 private:
  // Snake body segments, stored as (x, y) coordinates
  std::vector<std::pair<int, int>> segments_;
  
  // Current direction of movement (1 = right, -1 = left, 2 = down, -2 = up)
  int direction_;
  
  // Flag indicating whether the snake should grow in the next move
  bool should_grow_;
};

#endif  // INCLUDE_SNAKE_H_