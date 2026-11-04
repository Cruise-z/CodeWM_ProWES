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
#include "Game.h"

/// @brief Represents a position on the game grid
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
  /// @brief Constructs a new Snake instance
  /// @param start_position Initial position of the snake's head
  /// @param initial_length Initial length of the snake
  Snake(const Position& start_position, int initial_length);

  /// @brief Moves the snake one step in the current direction
  void Move();

  /// @brief Increases the snake's length by one segment
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return Position of the snake's head
  Position GetHead() const;

  /// @brief Gets the current length of the snake
  /// @return Length of the snake
  int GetLength() const;

  /// @brief Sets the direction the snake should move
  /// @param direction New direction for the snake
  void SetDirection(Direction direction);

 private:
  /// @brief Current position of the snake's head
  Position head_;

  /// @brief Current direction the snake is moving
  Direction direction_;

  /// @brief Vector storing all segments of the snake
  std::vector<Position> body_;

  /// @brief Current length of the snake
  int length_;
};

#endif  // INCLUDE_SNAKE_H_