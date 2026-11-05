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

namespace snake_game {

/// @brief Represents a snake in the game
class Snake {
 public:
  /// @brief Position type alias
  using Position = std::pair<int, int>;

  /// @brief Construct a new Snake object with default starting position
  Snake();

  /// @brief Move the snake in the current direction
  void move();

  /// @brief Grow the snake by adding a new segment at the tail
  void grow();

  /// @brief Set the snake's current position
  /// @param position New position to set
  void set_position(const Position& position);

  /// @brief Get the snake's current position
  /// @return Current position of the snake
  Position get_position() const;

  /// @brief Get the snake's current length
  /// @return Length of the snake
  size_t get_length() const;

 private:
  /// @brief Current position of the snake head
  Position position_;

  /// @brief Current length of the snake
  size_t length_;

  /// @brief Direction the snake is currently moving (1=up, 2=right, 3=down, 4=left)
  int direction_;
};

}  // namespace snake_game

#endif  // INCLUDE_SNAKE_H_