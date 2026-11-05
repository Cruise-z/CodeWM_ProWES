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

/// @brief Position structure to represent coordinates
struct Position {
  int16_t x;
  int16_t y;
  
  /// @brief Constructor for Position
  Position(int16_t x_pos, int16_t y_pos) : x(x_pos), y(y_pos) {}
};

/// @brief Snake entity class representing the game's snake
class Snake {
 public:
  /// @brief Constructs a new Snake instance at the given position
  /// @param initial_position The starting position of the snake
  explicit Snake(const Position& initial_position);

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Makes the snake grow by one segment
  void Grow();

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  uint16_t GetLength() const;

  /// @brief Gets the head position of the snake
  /// @return The position of the snake's head
  Position GetHeadPosition() const;

  /// @brief Gets all positions occupied by the snake
  /// @return Vector of positions representing the snake's body
  std::vector<Position> GetBodyPositions() const;

 private:
  /// @brief Vector storing all positions of the snake segments
  std::vector<Position> body_;

  /// @brief Current direction of snake movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_