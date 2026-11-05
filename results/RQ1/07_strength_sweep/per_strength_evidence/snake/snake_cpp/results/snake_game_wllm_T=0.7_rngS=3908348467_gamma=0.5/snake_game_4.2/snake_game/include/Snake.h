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

/// @brief Direction enum for snake movement
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Represents the snake entity in the game
class Snake {
 public:
  /// @brief Constructs a new Snake at the given position
  /// @param initial_position The starting position of the snake
  explicit Snake(std::pair<int, int> initial_position);

  /// @brief Moves the snake one step in the current direction
  void move();

  /// @brief Makes the snake grow by one segment
  void grow();

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  int get_length() const;

  /// @brief Gets the current head position of the snake
  /// @return The position of the snake's head
  std::pair<int, int> get_head() const;

 private:
  /// @brief The body segments of the snake
  std::vector<std::pair<int, int>> body_;

  /// @brief The current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_