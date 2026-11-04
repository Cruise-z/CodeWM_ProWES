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
 * This class manages the snake's position, length, and movement logic.
 * It provides methods for moving the snake and growing its body.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a starting position.
   * 
   * @param start_position The initial position of the snake's head.
   */
  explicit Snake(std::pair<int, int> start_position);

  /**
   * @brief Moves the snake one step in the current direction.
   * 
   * Updates the snake's body positions based on its current direction.
   * The head moves forward, and the tail follows.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is typically called when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return The number of segments in the snake.
   */
  size_t GetLength() const;

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return A pair representing the x and y coordinates of the head.
   */
  std::pair<int, int> GetHeadPosition() const;

  /**
   * @brief Gets all positions of the snake's body segments.
   * 
   * @return A vector of pairs representing the x and y coordinates of each segment.
   */
  std::vector<std::pair<int, int>> GetBodyPositions() const;

 private:
  // Snake body segments, stored from head to tail
  std::vector<std::pair<int, int>> body_;
  
  // Current direction of movement (1, 0) = right, (-1, 0) = left, (0, 1) = up, (0, -1) = down
  std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_