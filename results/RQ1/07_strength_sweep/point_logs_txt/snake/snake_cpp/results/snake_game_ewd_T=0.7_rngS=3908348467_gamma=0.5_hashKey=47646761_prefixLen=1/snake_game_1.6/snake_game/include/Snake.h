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

/// @brief Direction enumeration for snake movement
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Represents the snake entity in the game
class Snake {
 public:
  /// @brief Constructs a snake with an initial head position
  /// @param head_position Initial position of the snake's head
  explicit Snake(std::pair<int, int> head_position);

  /// @brief Moves the snake in the specified direction
  /// @param direction Direction to move the snake
  void Move(Direction direction);

  /// @brief Makes the snake grow by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current length of the snake
  /// @return Number of segments in the snake
  size_t GetLength() const;

  /// @brief Gets the current head position of the snake
  /// @return Pair representing (row, column) of the head
  std::pair<int, int> GetHeadPosition() const;

  /// @brief Gets all positions of the snake segments
  /// @return Vector of pairs representing each segment's position
  std::vector<std::pair<int, int>> GetPositions() const;

 private:
  /// @brief Vector storing all positions of the snake segments
  std::vector<std::pair<int, int>> positions_;

  /// @brief Current direction of snake movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_