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

class Snake {
 public:
  // Default constructor
  Snake();

  // Constructor with initial position
  explicit Snake(const Position& initial_position);

  // Deleted copy constructor
  Snake(const Snake&) = delete;

  // Deleted assignment operator
  Snake& operator=(const Snake&) = delete;

  // Move the snake in the specified direction
  void Move(Direction direction);

  // Grow the snake by adding a new segment at the tail
  void Grow();

  // Get the current position of the snake's head
  Position GetHeadPosition() const;

  // Get the current length of the snake
  size_t GetLength() const;

  // Set the snake's position (for testing purposes)
  void SetPosition(const Position& position);

 private:
  std::vector<Position> segments_;
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_