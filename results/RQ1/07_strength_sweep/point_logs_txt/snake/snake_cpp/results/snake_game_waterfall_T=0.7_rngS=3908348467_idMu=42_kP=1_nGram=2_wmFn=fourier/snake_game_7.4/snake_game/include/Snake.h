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
  /// @brief Construct a new Snake object
  Snake();

  /// @brief Move the snake in the specified direction
  /// @param direction Direction to move the snake
  void Move(Direction direction);

  /// @brief Grow the snake by adding a segment at the tail
  void Grow();

  /// @brief Get the current length of the snake
  /// @return Length of the snake
  int GetLength() const;

  /// @brief Set the snake's position
  /// @param x X coordinate
  /// @param y Y coordinate
  void SetPosition(int x, int y);

  /// @brief Get the snake's head position
  /// @return Pair of (x, y) coordinates
  std::pair<int, int> GetHeadPosition() const;

 private:
  /// @brief Snake body segments represented as pairs of (x, y) coordinates
  std::vector<std::pair<int, int>> body_;

  /// @brief Current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_