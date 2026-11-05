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

/// @brief Represents a point on the game grid
using Position = std::pair<int, int>;

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Construct a new Snake object with initial position
  /// @param initial_position Starting position of the snake
  explicit Snake(const Position& initial_position = {0, 0});

  /// @brief Move the snake in the specified direction
  /// @param direction The direction to move (e.g., up, down, left, right)
  void move(const Position& direction);

  /// @brief Grow the snake by adding a segment at the tail
  void grow();

  /// @brief Get the current position of the snake's head
  /// @return The head position
  Position getHeadPosition() const;

  /// @brief Get the current length of the snake
  /// @return The number of segments in the snake
  size_t getLength() const;

  /// @brief Set the snake's head position
  /// @param position New head position
  void setPosition(const Position& position);

 private:
  /// @brief Vector storing all positions of the snake segments
  std::vector<Position> segments_;

  /// @brief Direction the snake is currently moving
  Position direction_;
};

#endif  // INCLUDE_SNAKE_H_