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

#include <utility>

/// @brief Direction enum for snake movement
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Position struct to represent coordinates
struct Position {
  int x;
  int y;
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Construct a new Snake object with default starting position
  Snake();

  /// @brief Move the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Grow the snake by adding a segment at the tail
  void Grow();

  /// @brief Get the current head position of the snake
  /// @return The head position
  Position GetHeadPosition() const;

  /// @brief Set the head position of the snake
  /// @param position The new head position
  void SetHeadPosition(Position position);

 private:
  /// @brief Current head position of the snake
  Position head_position_;

  /// @brief Current direction of the snake movement
  Direction direction_;

  /// @brief Size of the snake (number of segments)
  int size_;
};

#endif  // INCLUDE_SNAKE_H_