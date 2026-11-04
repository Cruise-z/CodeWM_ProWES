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

/// @brief Position structure for snake segments
struct Position {
  int x;
  int y;
  
  /// @brief Equality operator for Position
  bool operator==(const Position& other) const {
    return x == other.x && y == other.y;
  }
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
  /// @param position The new head position
  void SetHeadPosition(Position position);

  /// @brief Gets all segments of the snake
  /// @return Vector of positions representing snake segments
  std::vector<Position> GetSegments() const;

 private:
  /// @brief Vector storing all snake segments
  std::vector<Position> segments_;

  /// @brief Current direction of snake movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_