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

#include <utility>
#include <vector>

/// @brief Direction enumeration for snake movement
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Construct a new Snake object with default position and direction
  Snake();

  /// @brief Get the current position of the snake's head
  /// @return Pair of integers representing (x, y) coordinates
  std::pair<int, int> getPosition() const;

  /// @brief Get the current direction of the snake
  /// @return Direction enum value
  Direction getDirection() const;

  /// @brief Get the current length of the snake
  /// @return Integer representing snake length
  int getLength() const;

  /// @brief Set the position of the snake's head
  /// @param position Pair of integers representing (x, y) coordinates
  void setPosition(const std::pair<int, int>& position);

  /// @brief Set the direction of the snake
  /// @param direction Direction enum value
  void setDirection(Direction direction);

  /// @brief Move the snake one step in its current direction
  void move();

  /// @brief Grow the snake by adding a new segment at the tail
  void grow();

 private:
  /// @brief Current position of the snake's head
  std::pair<int, int> position_;

  /// @brief Current direction of the snake
  Direction direction_;

  /// @brief Vector storing all segments of the snake
  std::vector<std::pair<int, int>> segments_;

  /// @brief Default initial length of the snake
  static constexpr int kDefaultLength = 1;
};

#endif  // INCLUDE_SNAKE_H_