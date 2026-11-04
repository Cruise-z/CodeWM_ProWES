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

// Represents a point on the game grid
using Position = std::pair<int, int>;

class Snake {
 public:
  // Constructor initializes snake with initial body and direction
  explicit Snake(const std::vector<Position>& initial_body,
                 const Position& direction);

  // Move the snake in its current direction
  void Move();

  // Grow the snake by adding a new segment at the tail
  void Grow();

  // Get the current body of the snake
  const std::vector<Position>& GetBody() const;

  // Get the current direction of the snake
  const Position& GetDirection() const;

  // Set a new direction for the snake (prevents 180-degree turns)
  void SetDirection(const Position& new_direction);

 private:
  // Body segments of the snake
  std::vector<Position> body_;

  // Current direction of movement
  Position direction_;

  // Helper function to validate that a new direction is not opposite to current
  bool IsValidDirection(const Position& new_direction) const;
};

}  // namespace snake_game

#endif  // INCLUDE_SNAKE_H_