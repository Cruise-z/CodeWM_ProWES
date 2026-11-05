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
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Construct a new Snake object with default initial position
  Snake();

  /// @brief Move the snake in the specified direction
  /// @param direction Direction to move the snake
  void Move(Direction direction);

  /// @brief Grow the snake by adding a new segment at the tail
  void Grow();

  /// @brief Get the current head position of the snake
  /// @return Position of the snake's head
  Position GetHeadPosition() const;

  /// @brief Set the head position of the snake
  /// @param position New head position
  void SetHeadPosition(Position position);

 private:
  /// @brief Vector to store the snake segments
  std::vector<Position> segments_;

  /// @brief Current direction of the snake movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_