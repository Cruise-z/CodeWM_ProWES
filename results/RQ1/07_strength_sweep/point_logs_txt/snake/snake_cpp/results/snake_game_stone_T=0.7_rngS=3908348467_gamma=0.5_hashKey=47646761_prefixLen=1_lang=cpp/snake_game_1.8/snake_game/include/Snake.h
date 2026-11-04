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

/// @brief Represents a 2D coordinate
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

/// @brief Snake entity class representing the player's snake in the game
class Snake {
 public:
  /// @brief Constructs a new Snake with initial position and direction
  Snake();

  /// @brief Moves the snake one step in its current direction
  void Move();

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Sets the snake's direction (only changes if valid)
  void SetDirection(Direction direction);

  /// @brief Gets the current head position of the snake
  Position GetHeadPosition() const;

  /// @brief Gets the current length of the snake
  size_t GetLength() const;

  /// @brief Sets the snake's initial position
  void SetPosition(Position pos);

 private:
  /// @brief The body segments of the snake
  std::vector<Position> body_;

  /// @brief The current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_