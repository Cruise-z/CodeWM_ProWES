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

/// @brief Represents a point in 2D space
using Position = std::pair<int, int>;

/// @brief Snake entity in the game
class Snake {
 public:
  /// @brief Construct a new Snake object with default initial position
  Snake();

  /// @brief Move the snake in the current direction
  void move();

  /// @brief Grow the snake by adding a new segment at the tail
  void grow();

  /// @brief Set the snake's head position
  /// @param pos New position for the snake's head
  void set_position(const Position& pos);

  /// @brief Get the current position of the snake's head
  /// @return Position of the snake's head
  Position get_head_position() const;

  /// @brief Get the length of the snake
  /// @return Length of the snake
  size_t get_length() const;

 private:
  /// @brief Current position of the snake's head
  Position head_position_;

  /// @brief Body segments of the snake
  std::vector<Position> body_segments_;

  /// @brief Direction the snake is currently moving
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };

  /// @brief Current movement direction of the snake
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_