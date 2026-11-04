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

// Position represents a coordinate on the game map
struct Position {
  int x;
  int y;
  
  // Default constructor
  Position() : x(0), y(0) {}
  
  // Constructor with explicit values
  Position(int x_val, int y_val) : x(x_val), y(y_val) {}
};

class Snake {
 public:
  // Default constructor
  Snake();
  
  // Default destructor
  ~Snake() = default;
  
  // Deleted copy constructor
  Snake(const Snake&) = delete;
  
  // Deleted assignment operator
  Snake& operator=(const Snake&) = delete;
  
  // Move the snake in the given direction
  void Move(Direction direction);
  
  // Grow the snake by adding a new segment at the tail
  void Grow();
  
  // Get the current head position of the snake
  Position GetHead() const;
  
  // Get all segments of the snake
  std::vector<Position> GetSegments() const;
  
  // Set the position of the snake's head
  void SetPosition(const Position& pos);
  
  // Check if the snake has collided with itself
  bool CheckSelfCollision() const;

 private:
  // Snake body segments, stored as a vector of positions
  std::vector<Position> segments_;
  
  // Direction the snake is currently moving
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_