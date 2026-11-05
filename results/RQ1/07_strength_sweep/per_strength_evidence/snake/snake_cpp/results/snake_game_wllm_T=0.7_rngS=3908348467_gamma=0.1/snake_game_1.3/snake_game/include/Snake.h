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
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Represents the snake in the game
class Snake {
 public:
  /// @brief Constructs a new Snake instance at the given position
  /// @param initial_position The starting position of the snake
  explicit Snake(std::pair<int, int> initial_position);

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current size of the snake
  /// @return The number of segments in the snake
  size_t GetSize() const;

  /// @brief Gets the position of the snake's head
  /// @return The coordinates of the head position
  std::pair<int, int> GetHeadPosition() const;

  /// @brief Gets all positions of the snake segments
  /// @return Vector of coordinate pairs representing each segment
  std::vector<std::pair<int, int>> GetPositions() const;

 private:
  /// @brief The body segments of the snake
  std::vector<std::pair<int, int>> body_;

  /// @brief The current direction of movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_