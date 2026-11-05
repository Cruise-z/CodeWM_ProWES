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
 * It provides methods for moving the snake, growing its body, and retrieving
 * information about its current state.
 */
class Snake {
 public:
  // Type alias for position coordinates
  using Position = std::pair<int, int>;
  // Type alias for snake body segments
  using Body = std::vector<Position>;

  /**
   * @brief Constructs a new Snake instance with default starting position.
   * 
   * Initializes the snake with a single segment at the center of the map.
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
   * @brief Increases the snake's length by adding a new segment.
   * 
   * Called when the snake consumes food. The new segment is added at the
   * position where the snake's head currently is.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The coordinates of the snake's head segment
   */
  Position GetHeadPosition() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake's body
   */
  size_t GetLength() const;

  /**
   * @brief Sets the snake's current position.
   * 
   * @param position The new position for the snake's head
   */
  void SetPosition(const Position& position);

 private:
  // Snake body segments stored as (x, y) coordinates
  Body body_;
  
  // Current direction of movement (0: up, 1: right, 2: down, 3: left)
  int direction_;
};

#endif  // INCLUDE_SNAKE_H_