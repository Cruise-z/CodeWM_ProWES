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

/// @brief Position structure representing coordinates
struct Position {
  int x;
  int y;
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default position and direction
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return The head position
  Position GetHeadPosition() const;

  /// @brief Sets the head position of the snake
  /// @param pos The new head position
  void SetHeadPosition(Position pos);

  /// @brief Gets the current body segments of the snake
  /// @return Vector of body positions
  std::vector<Position> GetBody() const;

 private:
  /// @brief Current head position of the snake
  Position head_position_;

  /// @brief Current direction of movement
  Direction direction_;

  /// @brief Body segments of the snake
  std::vector<Position> body_;
};

#endif  // INCLUDE_SNAKE_H_