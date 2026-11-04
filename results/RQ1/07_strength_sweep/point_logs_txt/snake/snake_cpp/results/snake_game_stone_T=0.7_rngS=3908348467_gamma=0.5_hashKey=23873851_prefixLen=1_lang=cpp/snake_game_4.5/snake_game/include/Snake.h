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

/// @brief Represents the snake entity in the game, including its position and growth behavior.
class Snake {
 public:
  /// @brief Type alias for a 2D coordinate pair.
  using Position = std::pair<int, int>;

  /// @brief Type alias for a list of positions representing the snake's body.
  using Body = std::vector<Position>;

  /// @brief Default constructor initializes the snake at a default position.
  Snake();

  /// @brief Moves the snake one step in the current direction.
  void Move();

  /// @brief Increases the snake's size by adding a new segment at the tail.
  void Grow();

  /// @brief Gets the current position of the snake's head.
  /// @return The head position as a pair of integers.
  Position GetHeadPosition() const;

  /// @brief Gets the entire body of the snake.
  /// @return A vector of position pairs representing the snake's body.
  Body GetBody() const;

  /// @brief Sets the snake's head position.
  /// @param position The new head position.
  void SetHeadPosition(const Position& position);

 private:
  /// @brief The snake's body segments, represented as a list of coordinates.
  Body body_;

  /// @brief Current direction of movement (0: up, 1: right, 2: down, 3: left).
  int direction_;

  /// @brief Default initial position for the snake.
  static constexpr Position kDefaultPosition = {10, 10};
};

}  // namespace snake_game

#endif  // INCLUDE_SNAKE_H_