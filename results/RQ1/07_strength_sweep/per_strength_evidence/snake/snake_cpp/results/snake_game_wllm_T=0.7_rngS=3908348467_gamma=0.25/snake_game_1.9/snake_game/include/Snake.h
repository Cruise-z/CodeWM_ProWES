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

/// @brief Represents the direction of snake movement
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Represents a position on the game grid
struct Position {
  int x;
  int y;
  
  /// @brief Constructor for Position
  Position(int x_pos, int y_pos) : x(x_pos), y(y_pos) {}
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance
  /// @param start_position The initial position of the snake's head
  /// @param initial_length The initial length of the snake
  Snake(const Position& start_position, int initial_length);

  /// @brief Moves the snake one step in the current direction
  void Move();

  /// @brief Increases the snake's length by one segment
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return The head position
  Position GetHead() const;

  /// @brief Gets the current length of the snake
  /// @return The snake length
  int GetLength() const;

  /// @brief Sets the direction of the snake movement
  /// @param direction The new direction
  void SetDirection(Direction direction);

 private:
  /// @brief The body segments of the snake
  std::vector<Position> body_;

  /// @brief The current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_