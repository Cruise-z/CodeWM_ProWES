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

/// @brief Represents a point in the game grid
using Position = std::pair<int, int>;

/// @brief Snake entity in the game
class Snake {
 public:
  /// @brief Construct a new Snake object with default starting position and length
  Snake();

  /// @brief Move the snake in the current direction
  void move();

  /// @brief Grow the snake by one segment
  void grow();

  /// @brief Set the snake's position
  /// @param pos New position to set
  void set_position(const Position& pos);

  /// @brief Get the snake's current position
  /// @return Current position of the snake's head
  Position get_position() const;

  /// @brief Get the snake's current length
  /// @return Length of the snake
  int get_length() const;

 private:
  /// @brief Current position of the snake's head
  Position position_;

  /// @brief Current length of the snake
  int length_;

  /// @brief Direction the snake is currently moving
  /// 0: up, 1: right, 2: down, 3: left
  int direction_;
};

#endif  // INCLUDE_SNAKE_H_