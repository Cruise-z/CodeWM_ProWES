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
 * @brief Represents the snake in the game.
 * 
 * This class manages the snake's position, length, and movement logic.
 */
class Snake {
 public:
  /// @brief Type alias for a position coordinate.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Snake instance.
   * 
   * @param initial_position The starting position of the snake.
   */
  explicit Snake(const Position& initial_position);

  /**
   * @brief Moves the snake one step in the current direction.
   * 
   * Updates the snake's body positions based on its current direction.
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
   * @return size_t The number of segments in the snake.
   */
  size_t GetLength() const;

  /**
   * @brief Gets the current head position of the snake.
   * 
   * @return Position The coordinates of the snake's head.
   */
  Position GetHeadPosition() const;

  /**
   * @brief Gets all positions occupied by the snake.
   * 
   * @return std::vector<Position> Vector containing all snake segment positions.
   */
  std::vector<Position> GetPositions() const;

 private:
  /// @brief The body segments of the snake.
  std::vector<Position> body_;

  /// @brief The current direction of the snake's movement.
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };

  /// @brief Current movement direction of the snake.
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_