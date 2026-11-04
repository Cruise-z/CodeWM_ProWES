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

/// @brief Direction enumeration for snake movement
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Position type alias for coordinates
using Position = std::pair<int, int>;

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Construct a new Snake object with default initial position and length
  Snake();

  /// @brief Move the snake in the specified direction
  /// @param direction The direction to move
  void move(Direction direction);

  /// @brief Grow the snake by one segment
  void grow();

  /// @brief Get the current length of the snake
  /// @return The length of the snake
  int getLength() const;

  /// @brief Get the current position of the snake's head
  /// @return The head position
  Position getHeadPosition() const;

  /// @brief Set the position of the snake's head
  /// @param position The new head position
  void setPosition(Position position);

 private:
  /// @brief The snake body segments
  std::vector<Position> body_;

  /// @brief The current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_