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
  /// @param position The new position to set
  void set_position(const Position& position);

  /// @brief Get the snake's current position
  /// @return The current position of the snake's head
  Position get_position() const;

  /// @brief Get the length of the snake
  /// @return The number of segments in the snake
  size_t get_length() const;

  /// @brief Get the snake's body segments
  /// @return Vector of positions representing each segment
  const std::vector<Position>& get_body() const;

 private:
  /// @brief The snake's body segments
  std::vector<Position> body_;

  /// @brief Current direction of movement (1=up, -1=down, 2=right, -2=left)
  int direction_;

  /// @brief Initial snake length
  static constexpr size_t kInitialLength = 3;
};

#endif  // INCLUDE_SNAKE_H_