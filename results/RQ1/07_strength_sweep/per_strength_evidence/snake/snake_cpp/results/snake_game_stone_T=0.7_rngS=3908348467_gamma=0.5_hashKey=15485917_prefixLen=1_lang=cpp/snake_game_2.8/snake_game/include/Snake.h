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

// Forward declaration to avoid circular dependency
class Map;

/**
 * @brief Direction enum for snake movement.
 */
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/**
 * @brief Represents the snake in the game.
 * 
 * This class handles the snake's movement, growth, and position tracking.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * @param initial_position The starting position of the snake's head.
   */
  explicit Snake(std::pair<int, int> initial_position);

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's body positions based on the given direction.
   * 
   * @param direction The direction to move the snake.
   */
  void Move(Direction direction);

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is called when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Gets the current head position of the snake.
   * 
   * @return The coordinates of the snake's head.
   */
  std::pair<int, int> GetHead() const;

  /**
   * @brief Gets the current size of the snake.
   * 
   * @return The number of segments in the snake.
   */
  size_t GetSize() const;

  /**
   * @brief Gets the positions of all snake segments.
   * 
   * @return A vector containing the positions of all snake segments.
   */
  const std::vector<std::pair<int, int>>& GetSegments() const;

 private:
  // Snake body segments, stored with head at index 0
  std::vector<std::pair<int, int>> segments_;

  // Current direction of movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_