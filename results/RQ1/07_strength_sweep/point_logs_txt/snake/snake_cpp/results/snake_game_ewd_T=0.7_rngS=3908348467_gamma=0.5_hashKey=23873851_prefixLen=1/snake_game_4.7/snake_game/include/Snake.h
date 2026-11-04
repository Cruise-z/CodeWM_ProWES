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

/// @brief Represents the snake entity in the game, handling movement and growth.
class Snake {
 public:
  /// @brief Direction enum for snake movement.
  enum class Direction {
    kUp,
    kDown,
    kLeft,
    kRight
  };

  /// @brief Constructs a new Snake instance with initial position and direction.
  Snake();

  /// @brief Moves the snake one step in its current direction.
  void Move();

  /// @brief Increases the snake's length by one segment.
  void Grow();

  /// @brief Gets the current head position of the snake.
  /// @return Pair representing (row, column) of the snake head.
  std::pair<int, int> GetHeadPosition() const;

  /// @brief Gets the current direction of the snake.
  /// @return The current direction of the snake.
  Direction GetDirection() const;

  /// @brief Sets the direction of the snake.
  /// @param direction The new direction for the snake.
  void SetDirection(Direction direction);

  /// @brief Gets all segments of the snake.
  /// @return Vector of pairs representing each segment's (row, column) position.
  const std::vector<std::pair<int, int>>& GetSegments() const;

  /// @brief Resets the snake to its initial state.
  void Reset();

 private:
  /// @brief Current direction of the snake.
  Direction direction_;

  /// @brief Vector storing all segments of the snake.
  std::vector<std::pair<int, int>> segments_;

  /// @brief Initial snake length.
  static constexpr int kInitialLength = 3;

  /// @brief Initial snake head position.
  static constexpr int kInitialHeadRow = 10;
  static constexpr int kInitialHeadCol = 10;
};

}  // namespace snake_game

#endif  // INCLUDE_SNAKE_H_