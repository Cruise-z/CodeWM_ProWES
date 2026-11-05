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

/// @brief Snake entity that moves and grows in the game
class Snake {
 public:
  /// @brief Constructs a new Snake at the given position
  /// @param initial_position The starting position of the snake
  explicit Snake(const Position& initial_position);

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move (e.g., up, down, left, right)
  void move(const Position& direction);

  /// @brief Makes the snake grow by one segment
  void grow();

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  size_t get_length() const;

  /// @brief Gets the current head position of the snake
  /// @return The position of the snake's head
  Position get_head() const;

  /// @brief Gets all positions occupied by the snake
  /// @return A vector of positions representing the snake's body
  std::vector<Position> get_body() const;

 private:
  /// @brief The body of the snake represented as a list of positions
  std::vector<Position> body_;

  /// @brief Direction the snake is currently moving
  Position direction_;
};

#endif  // INCLUDE_SNAKE_H_