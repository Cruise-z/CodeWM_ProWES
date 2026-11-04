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

/// @brief Represents a 2D position
struct Position {
  int32_t x;
  int32_t y;
};

/// @brief Direction of snake movement
enum class Direction : int8_t {
  kUp = 0,
  kDown = 1,
  kLeft = 2,
  kRight = 3
};

/// @brief Snake entity in the game
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default position and direction
  Snake();

  /// @brief Moves the snake one step in its current direction
  void Move();

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return Position of the snake's head
  Position GetHeadPosition() const;

  /// @brief Sets the head position of the snake
  /// @param pos New head position
  void SetHeadPosition(const Position& pos);

  /// @brief Gets the current direction of the snake
  /// @return Direction of the snake
  Direction GetDirection() const;

  /// @brief Sets the direction of the snake
  /// @param direction New direction
  void SetDirection(Direction direction);

  /// @brief Gets all segments of the snake
  /// @return Vector of positions representing each segment
  std::vector<Position> GetSegments() const;

 private:
  /// @brief Current head position of the snake
  Position head_position_;

  /// @brief Current direction of the snake
  Direction direction_;

  /// @brief All segments of the snake body
  std::vector<Position> segments_;
};

#endif  // INCLUDE_SNAKE_H_