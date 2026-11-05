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

// Enumeration for snake movement directions
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

// Structure representing a 2D coordinate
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
  // Constructs a new snake with default starting position and length
  Snake();
  
  // Moves the snake in the specified direction
  void Move(Direction direction);
  
  // Grows the snake by adding a new segment at the tail
  void Grow();
  
  // Gets the current head position of the snake
  Position GetHeadPosition() const;
  
  // Gets the current body segments of the snake
  std::vector<Position> GetBody() const;

 private:
  // Snake body segments, where index 0 is the head
  std::vector<Position> body_;
  
  // Current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_