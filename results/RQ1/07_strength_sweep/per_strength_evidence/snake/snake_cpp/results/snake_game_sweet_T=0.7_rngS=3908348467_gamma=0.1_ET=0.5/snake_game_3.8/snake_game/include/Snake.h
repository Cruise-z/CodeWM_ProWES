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

/// @brief Direction the snake can move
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

  /// @brief Makes the snake grow by one segment
  void Grow();

  /// @brief Gets the current position of the snake's head
  /// @return The head position
  Position GetPosition() const;

  /// @brief Gets the current length of the snake
  /// @return The snake length
  uint32_t GetLength() const;

 private:
  /// @brief The body segments of the snake
  std::vector<Position> body_;

  /// @brief The current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_