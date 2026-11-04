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

  /// @brief Sets the direction for the snake to move.
  /// @param direction The new direction for the snake.
  void SetDirection(Direction direction);

  /// @brief Gets the current direction of the snake.
  /// @return The current direction of the snake.
  Direction GetDirection() const;

  /// @brief Gets the current position of the snake's head.
  /// @return The coordinates of the snake's head.
  std::pair<int, int> GetHeadPosition() const;

  /// @brief Gets all segments of the snake.
  /// @return Vector containing all snake segment positions.
  const std::vector<std::pair<int, int>>& GetSegments() const;

  /// @brief Checks if the snake has collided with itself.
  /// @return True if the snake has collided with itself, false otherwise.
  bool HasCollidedWithSelf() const;

 private:
  /// @brief The list of positions making up the snake body.
  std::vector<std::pair<int, int>> segments_;

  /// @brief Current direction of snake movement.
  Direction direction_;

  /// @brief Initial snake length.
  static constexpr int kInitialLength = 3;
  
  /// @brief Initial snake head position.
  static constexpr int kInitialX = 10;
  static constexpr int kInitialY = 10;
};

}  // namespace snake_game

#endif  // INCLUDE_SNAKE_H_