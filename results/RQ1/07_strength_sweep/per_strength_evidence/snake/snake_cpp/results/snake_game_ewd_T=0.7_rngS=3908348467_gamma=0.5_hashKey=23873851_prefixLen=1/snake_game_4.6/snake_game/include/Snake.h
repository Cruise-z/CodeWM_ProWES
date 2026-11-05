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

/// @brief Represents the snake entity in the game, including its position,
/// direction, and growth mechanics.
class Snake {
 public:
  /// @brief Direction the snake is currently moving.
  enum class Direction {
    kUp,
    kDown,
    kLeft,
    kRight
  };

  /// @brief Default constructor initializes snake at a starting position.
  Snake();

  /// @brief Moves the snake one step in its current direction.
  void Move();

  /// @brief Increases the snake's length by adding a new segment at the tail.
  void Grow();

  /// @brief Changes the direction of the snake, with validation to prevent 180-degree turns.
  /// @param direction New direction for the snake.
  void ChangeDirection(Direction direction);

  /// @brief Gets the current head position of the snake.
  /// @return Pair of (row, column) coordinates representing the head position.
  std::pair<int, int> GetHeadPosition() const;

  /// @brief Gets the current direction of the snake.
  /// @return The direction enum value indicating current movement direction.
  Direction GetDirection() const;

  /// @brief Gets all segments of the snake.
  /// @return Vector of pairs representing each segment's position.
  std::vector<std::pair<int, int>> GetSegments() const;

  /// @brief Checks if the snake has collided with itself.
  /// @return True if the snake has collided with itself, false otherwise.
  bool HasCollidedWithSelf() const;

 private:
  /// @brief Current direction the snake is moving.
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