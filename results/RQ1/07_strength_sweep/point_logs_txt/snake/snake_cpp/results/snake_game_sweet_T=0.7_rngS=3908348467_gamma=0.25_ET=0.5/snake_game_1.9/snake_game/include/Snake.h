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
#include "Map.h"

/// @brief Represents a position in the game grid
struct Position {
  int x;
  int y;
};

/// @brief Direction the snake can move
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default position and direction
  Snake();

  /// @brief Moves the snake one step in its current direction
  void Move();

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return Position of the snake's head
  Position GetHeadPosition() const;

  /// @brief Sets the head position of the snake
  /// @param pos New head position
  void SetHeadPosition(const Position& pos);

  /// @brief Changes the direction of the snake
  /// @param direction New direction to move
  void ChangeDirection(Direction direction);

  /// @brief Gets the current direction of the snake
  /// @return Current direction of the snake
  Direction GetDirection() const;

  /// @brief Gets the current length of the snake
  /// @return Number of segments in the snake
  size_t GetLength() const;

 private:
  /// @brief Vector storing all positions of the snake segments
  std::vector<Position> segments_;

  /// @brief Current direction the snake is moving
  Direction direction_;

  /// @brief Default initial position for the snake
  static constexpr Position kDefaultPosition{0, 0};

  /// @brief Default initial direction for the snake
  static constexpr Direction kDefaultDirection = Direction::kRight;
};

#endif  // INCLUDE_SNAKE_H_