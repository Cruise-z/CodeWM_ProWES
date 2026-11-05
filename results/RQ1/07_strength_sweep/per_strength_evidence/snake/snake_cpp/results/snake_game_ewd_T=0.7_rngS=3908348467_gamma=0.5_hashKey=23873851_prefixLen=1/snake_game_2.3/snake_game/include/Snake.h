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
  /// @brief Constructs a new Snake instance with default position and length
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move the snake
  void move(Direction direction);

  /// @brief Increases the length of the snake by one segment
  void grow();

  /// @brief Gets the current position of the snake's head
  /// @return The coordinates of the snake's head as a pair
  std::pair<int, int> get_head_position() const;

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  int get_length() const;

  /// @brief Sets the position of the snake's head
  /// @param position The new head position as a pair
  void set_position(std::pair<int, int> position);

 private:
  /// @brief The current position of the snake's head
  std::pair<int, int> head_position_;

  /// @brief The current length of the snake
  int length_;

  /// @brief The direction the snake is currently moving
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_