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

// Forward declaration to avoid circular dependency
class Map;

enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

class Snake {
 public:
  // Constructor initializes the snake with a starting position
  explicit Snake(std::pair<int, int> start_position);

  // Move the snake in the specified direction
  void Move(Direction direction);

  // Grow the snake by adding a new segment at the tail
  void Grow();

  // Get the current head position of the snake
  std::pair<int, int> GetHeadPosition() const;

  // Get the current body segments of the snake
  const std::vector<std::pair<int, int>>& GetBody() const;

  // Check if the snake has collided with itself
  bool HasSelfCollision() const;

 private:
  // Snake body segments, stored as (x, y) coordinates
  std::vector<std::pair<int, int>> body_;

  // Current direction of movement
  Direction direction_;

  // Helper method to calculate next head position based on current direction
  std::pair<int, int> CalculateNextHeadPosition(
      const std::pair<int, int>& current_head,
      Direction direction) const;
};

#endif  // INCLUDE_SNAKE_H_