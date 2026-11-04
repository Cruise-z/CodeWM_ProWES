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

/// @brief Direction enumeration for snake movement
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Position structure representing a coordinate on the game map
struct Position {
  int x;
  int y;
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance
  /// @param start_position Initial position of the snake's head
  /// @param initial_length Initial length of the snake
  Snake(const Position& start_position, int initial_length);

  /// @brief Moves the snake in the specified direction
  /// @param direction Direction to move the snake
  void Move(Direction direction);

  /// @brief Increases the snake's length by one segment
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return Position of the snake's head
  Position GetHead() const;

  /// @brief Gets the current length of the snake
  /// @return Length of the snake
  int GetLength() const;

 private:
  /// @brief Vector storing all segments of the snake
  std::vector<Position> segments_;

  /// @brief Current direction of snake movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_