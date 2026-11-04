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
#include "Map.h"

enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

struct Position {
  int x;
  int y;
};

class Snake {
 public:
  // Constructor initializes snake with default position and direction
  Snake();

  // Move the snake in the current direction
  void Move();

  // Grow the snake by adding a new segment at the tail
  void Grow();

  // Get the current head position of the snake
  Position GetHeadPosition() const;

  // Check if the snake collides with itself or boundaries
  bool CheckCollision(const Map& map) const;

  // Change the direction of the snake
  void SetDirection(Direction direction);

 private:
  // Snake body segments
  std::vector<Position> body_;

  // Current direction of movement
  Direction direction_;

  // Get the next position based on current head position and direction
  Position GetNextHeadPosition() const;
};

#endif  // INCLUDE_SNAKE_H_