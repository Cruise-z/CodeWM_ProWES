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

/// @brief Represents the snake in the game, including its position and growth behavior.
class Snake {
 public:
  /// @brief Constructs a new Snake at the specified starting position.
  /// @param start_position The initial position of the snake's head.
  explicit Snake(std::pair<int, int> start_position);

  /// @brief Moves the snake in the current direction by one unit.
  void move();

  /// @brief Increases the snake's length by one segment.
  void grow();

  /// @brief Gets the current length of the snake.
  /// @return The number of segments in the snake.
  int get_length() const;

  /// @brief Gets the current position of the snake's head.
  /// @return The x,y coordinates of the snake's head.
  std::pair<int, int> get_head_position() const;

  /// @brief Gets all positions occupied by the snake.
  /// @return Vector of x,y coordinates representing each segment.
  std::vector<std::pair<int, int>> get_positions() const;

 private:
  /// @brief The list of positions occupied by the snake segments.
  std::vector<std::pair<int, int>> positions_;

  /// @brief The current direction of movement (1, 0) = right, (-1, 0) = left, etc.
  std::pair<int, int> direction_;
};

}  // namespace snake_game

#endif  // INCLUDE_SNAKE_H_