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
  /// @brief Constructs a new Snake instance with default position at origin
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return A pair representing (x, y) coordinates of the head
  std::pair<int, int> GetHeadPosition() const;

  /// @brief Gets the current body segments of the snake
  /// @return A vector of pairs representing (x, y) coordinates of each segment
  std::vector<std::pair<int, int>> GetBodySegments() const;

 private:
  /// @brief The body segments of the snake, where index 0 is the head
  std::vector<std::pair<int, int>> body_segments_;

  /// @brief The current direction of the snake's movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_