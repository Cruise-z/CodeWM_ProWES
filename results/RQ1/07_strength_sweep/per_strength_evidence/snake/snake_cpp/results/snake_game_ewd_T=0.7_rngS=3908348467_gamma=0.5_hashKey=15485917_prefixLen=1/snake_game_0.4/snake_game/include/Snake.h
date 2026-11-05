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

/// @brief Represents a snake entity in the game
class Snake {
 public:
  /// @brief Position type alias for clarity
  using Position = std::pair<int, int>;

  /// @brief Constructs a new Snake with initial head position
  /// @param head_position Initial position of the snake's head
  explicit Snake(const Position& head_position);

  /// @brief Moves the snake one step in the current direction
  void Move();

  /// @brief Increases the snake's length by one segment
  void Grow();

  /// @brief Gets the current length of the snake
  /// @return Number of segments in the snake
  size_t GetLength() const;

  /// @brief Gets the current head position of the snake
  /// @return Head position as (x, y) pair
  Position GetHeadPosition() const;

  /// @brief Gets all positions occupied by the snake
  /// @return Vector of positions representing the snake's body
  std::vector<Position> GetBodyPositions() const;

 private:
  /// @brief The snake's body segments, stored as (x, y) coordinates
  std::vector<Position> body_;

  /// @brief Current direction of snake movement
  enum class Direction {
    kUp,
    kDown,
    kLeft,
    kRight
  };

  /// @brief Current movement direction
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_