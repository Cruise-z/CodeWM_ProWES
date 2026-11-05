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
  
  /// @brief Default constructor initializes to (0, 0)
  Position() : x(0), y(0) {}
  
  /// @brief Constructor with explicit coordinates
  Position(int x, int y) : x(x), y(y) {}
};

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
  /// @brief Constructs a new Snake instance with default position and length
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return The head position
  Position GetHeadPosition() const;

  /// @brief Gets the current body segments of the snake
  /// @return Vector of body positions
  std::vector<Position> GetBody() const;

  /// @brief Checks if the snake has collided with itself
  /// @return True if collision occurred, false otherwise
  bool HasCollidedWithSelf() const;

 private:
  /// @brief The body segments of the snake
  std::vector<Position> body_;

  /// @brief The current direction of movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_