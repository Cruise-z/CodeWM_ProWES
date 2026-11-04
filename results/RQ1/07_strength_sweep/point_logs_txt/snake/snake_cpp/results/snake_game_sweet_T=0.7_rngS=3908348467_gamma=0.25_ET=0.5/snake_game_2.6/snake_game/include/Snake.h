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

/// @brief Represents the snake entity in the game
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default position at (0,0)
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move ('U', 'D', 'L', 'R')
  void Move(char direction);

  /// @brief Makes the snake grow by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current positions of all segments of the snake
  /// @return Vector of pairs representing (row, column) positions
  const std::vector<std::pair<int, int>>& GetPosition() const;

 private:
  /// @brief The body segments of the snake, stored as (row, column) coordinates
  std::vector<std::pair<int, int>> body_;
};

#endif  // INCLUDE_SNAKE_H_