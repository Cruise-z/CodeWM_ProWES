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
#include "Map.h"

/// @brief Direction of snake movement
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Represents the snake in the game
class Snake {
 public:
  /// @brief Construct a new Snake object with default position and length
  Snake();

  /// @brief Move the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Grow the snake by adding a new segment at the tail
  void Grow();

  /// @brief Get the current position of the snake's head
  /// @return The position as a std::pair<int, int>
  std::pair<int, int> GetHeadPosition() const;

  /// @brief Get the current length of the snake
  /// @return The length as an integer
  int GetLength() const;

  /// @brief Set the position of the snake's head
  /// @param position The new head position
  void SetPosition(const std::pair<int, int>& position);

 private:
  /// @brief The body segments of the snake
  std::vector<std::pair<int, int>> body_;

  /// @brief The direction the snake is currently moving
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_