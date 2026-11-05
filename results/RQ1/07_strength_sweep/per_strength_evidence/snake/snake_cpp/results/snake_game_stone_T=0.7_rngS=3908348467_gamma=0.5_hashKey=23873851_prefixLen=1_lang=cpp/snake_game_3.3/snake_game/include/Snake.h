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

/// @brief Represents the snake entity in the game
class Snake {
 public:
  /// @brief Construct a new Snake object with default initial position and length
  Snake();

  /// @brief Move the snake one step in its current direction
  void move();

  /// @brief Grow the snake by adding a new segment at the tail
  void grow();

  /// @brief Set the snake's current position
  /// @param pos New position to set
  void set_position(const Position& pos);

  /// @brief Get the snake's current position (head)
  /// @return Current head position
  Position get_position() const;

  /// @brief Get the snake's current length
  /// @return Length of the snake
  size_t get_length() const;

 private:
  /// @brief The snake's body segments
  std::vector<Position> body_;

  /// @brief Current direction of movement
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };
  
  /// @brief Current movement direction
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_