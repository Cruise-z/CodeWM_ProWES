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

/// @brief Represents the snake entity in the game
class Snake {
 public:
  /// @brief Constructs a new Snake instance with initial position at (0, 0)
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move the snake
  void Move(Direction direction);

  /// @brief Makes the snake grow by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current positions of all snake segments
  /// @return Vector of (x, y) coordinate pairs representing snake segments
  const std::vector<std::pair<int, int>>& GetPosition() const;

  /// @brief Sets the snake's position directly (used for testing)
  /// @param position Vector of (x, y) coordinate pairs
  void SetPosition(const std::vector<std::pair<int, int>>& position);

 private:
  /// @brief Vector storing the positions of all snake segments
  std::vector<std::pair<int, int>> position_;
};

#endif  // INCLUDE_SNAKE_H_