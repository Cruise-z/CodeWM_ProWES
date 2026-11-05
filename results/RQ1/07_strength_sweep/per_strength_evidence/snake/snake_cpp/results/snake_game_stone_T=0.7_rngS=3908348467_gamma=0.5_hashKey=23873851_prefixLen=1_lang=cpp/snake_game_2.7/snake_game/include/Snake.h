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

// Enum to represent direction of snake movement
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

// Position represents a coordinate on the game map
using Position = std::pair<int, int>;

class Snake {
 public:
  // Constructor initializes snake with initial head position
  explicit Snake(const Position& head_position);

  // Move the snake in the specified direction
  void Move(Direction direction);

  // Grow the snake by adding a new segment at the tail
  void Grow();

  // Get current length of the snake
  size_t GetLength() const;

  // Get the position of the snake's head
  Position GetHeadPosition() const;

  // Get all positions occupied by the snake
  const std::vector<Position>& GetBody() const;

 private:
  // Snake body segments, stored as vector of positions
  std::vector<Position> body_;
  
  // Current direction of movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_