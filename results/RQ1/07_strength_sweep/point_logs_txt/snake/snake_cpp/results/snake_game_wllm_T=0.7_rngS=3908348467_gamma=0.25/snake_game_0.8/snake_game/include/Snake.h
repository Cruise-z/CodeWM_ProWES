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
#include <cstdint>

/// @brief Direction enumeration for snake movement
enum class Direction : int8_t {
  UP = 0,
  DOWN = 1,
  LEFT = 2,
  RIGHT = 3
};

/// @brief Position structure representing x,y coordinates
struct Position {
  int32_t x;
  int32_t y;
  
  /// @brief Default constructor
  Position() : x(0), y(0) {}
  
  /// @brief Constructor with explicit coordinates
  Position(int32_t x, int32_t y) : x(x), y(y) {}
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance at the given position
  /// @param initial_position Initial position of the snake's head
  explicit Snake(const Position& initial_position);

  /// @brief Moves the snake in the specified direction
  /// @param direction Direction to move the snake
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current length of the snake
  /// @return Length of the snake
  size_t GetLength() const;

  /// @brief Gets the position of the snake's head
  /// @return Position of the snake's head
  Position GetHeadPosition() const;

  /// @brief Gets all positions occupied by the snake
  /// @return Vector of positions occupied by the snake
  std::vector<Position> GetPositions() const;

 private:
  /// @brief Vector storing the positions of all snake segments
  std::vector<Position> positions_;

  /// @brief Current direction of snake movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_