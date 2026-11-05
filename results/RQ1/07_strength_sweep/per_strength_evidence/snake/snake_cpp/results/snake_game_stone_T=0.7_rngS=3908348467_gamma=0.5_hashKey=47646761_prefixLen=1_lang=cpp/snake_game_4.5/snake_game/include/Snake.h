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

// Forward declaration to avoid circular dependency
class Map;

/// @brief Represents a position on the game grid
using Position = std::pair<int, int>;

/// @brief Enum representing possible movement directions
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default starting position
  Snake();

  /// @brief Constructs a new Snake instance with specified starting position
  /// @param start_position The initial position of the snake's head
  explicit Snake(Position start_position);

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move the snake
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current positions of all segments of the snake
  /// @return Vector of positions representing the snake's body
  const std::vector<Position>& GetPosition() const;

  /// @brief Gets the current head position of the snake
  /// @return Position of the snake's head
  Position GetHeadPosition() const;

  /// @brief Checks if the snake has collided with itself
  /// @return True if the snake has collided with itself, false otherwise
  bool IsSelfCollision() const;

 private:
  /// @brief The positions of all segments of the snake
  std::vector<Position> body_;

  /// @brief The current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_