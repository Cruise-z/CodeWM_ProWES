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

/// @brief Represents a point in the game grid
using Position = std::pair<int, int>;

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance at the given position
  /// @param initial_position The starting position of the snake
  explicit Snake(const Position& initial_position);

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move (e.g., up, down, left, right)
  void Move(const Position& direction);

  /// @brief Makes the snake grow by one segment
  void Grow();

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  size_t GetLength() const;

  /// @brief Gets the current head position of the snake
  /// @return The position of the snake's head
  Position GetHead() const;

  /// @brief Gets all positions occupied by the snake
  /// @return A vector containing all snake segment positions
  std::vector<Position> GetPositions() const;

 private:
  /// @brief The body segments of the snake
  std::vector<Position> body_;
};

#endif  // INCLUDE_SNAKE_H_