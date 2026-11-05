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

// Direction enum for snake movement
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

// Position struct to represent coordinates
struct Position {
  int x;
  int y;
  
  // Default constructor
  Position() : x(0), y(0) {}
  
  // Parameterized constructor
  Position(int x, int y) : x(x), y(y) {}
};

class Snake {
 public:
  // Constructor that initializes the snake with a starting position
  explicit Snake(const Position& start_position);
  
  // Move the snake in the specified direction
  void Move(Direction direction);
  
  // Grow the snake by adding a new segment at the tail
  void Grow();
  
  // Get the current head position of the snake
  Position GetHeadPosition() const;
  
  // Get the current length of the snake
  size_t GetLength() const;
  
  // Get all segments of the snake
  const std::vector<Position>& GetSegments() const;

 private:
  // Vector to store all segments of the snake
  std::vector<Position> segments_;
  
  // Current direction of movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_