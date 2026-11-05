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

/// @brief Direction enum for snake movement
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Position struct to represent coordinates
struct Position {
  int x;
  int y;
  
  /// @brief Default constructor
  Position() : x(0), y(0) {}
  
  /// @brief Constructor with explicit coordinates
  Position(int x, int y) : x(x), y(y) {}
};

/// @brief Snake entity class that manages snake movement and growth
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default starting position
  Snake();

  /// @brief Constructs a new Snake instance with specified starting position
  /// @param start_pos The initial position of the snake's head
  Snake(const Position& start_pos);

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move the snake
  void Move(Direction direction);

  /// @brief Makes the snake grow by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return The position of the snake's head
  Position GetHeadPosition() const;

  /// @brief Gets the current body positions of the snake
  /// @return A vector of positions representing the snake's body
  std::vector<Position> GetBodyPositions() const;

  /// @brief Checks if the snake has collided with itself
  /// @return True if the snake has collided with itself, false otherwise
  bool HasCollisionWithSelf() const;

 private:
  /// @brief The snake's body segments represented as positions
  std::vector<Position> body_;

  /// @brief The current direction the snake is moving
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_