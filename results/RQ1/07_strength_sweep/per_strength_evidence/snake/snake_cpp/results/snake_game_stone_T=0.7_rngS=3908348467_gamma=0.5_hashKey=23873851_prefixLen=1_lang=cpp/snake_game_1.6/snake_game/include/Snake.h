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

/// @brief Represents a position on the game grid
struct Position {
  int x;
  int y;
  
  /// @brief Equality operator for Position
  bool operator==(const Position& other) const {
    return x == other.x && y == other.y;
  }
};

/// @brief Direction the snake can move
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Represents the snake entity in the game
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default starting position
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return The head position
  Position GetHeadPosition() const;

  /// @brief Gets the body segments of the snake
  /// @return Vector of body positions
  const std::vector<Position>& GetBody() const;

  /// @brief Checks if the snake collides with itself
  /// @return True if collision detected, false otherwise
  bool CheckSelfCollision() const;

 private:
  /// @brief The body segments of the snake, including head
  std::vector<Position> body_;

  /// @brief The current direction of movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_