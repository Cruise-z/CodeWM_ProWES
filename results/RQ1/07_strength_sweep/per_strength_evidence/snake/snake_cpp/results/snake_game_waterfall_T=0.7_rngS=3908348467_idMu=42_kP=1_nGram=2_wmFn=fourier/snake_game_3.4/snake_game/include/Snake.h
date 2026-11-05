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

// Structure to represent a coordinate point
struct Point {
  int x;
  int y;
  
  // Default constructor
  Point() : x(0), y(0) {}
  
  // Parameterized constructor
  Point(int x, int y) : x(x), y(y) {}
};

class Snake {
 public:
  // Constructor initializes the snake with a starting position and direction
  explicit Snake(const Point& start_position, Direction direction);

  // Deleted copy constructor and assignment operator
  Snake(const Snake&) = delete;
  Snake& operator=(const Snake&) = delete;

  // Move the snake in its current direction
  void Move();

  // Grow the snake by adding a new segment at the tail
  void Grow();

  // Get the current head position of the snake
  const Point& GetHeadPosition() const;

  // Get the current direction of the snake
  Direction GetDirection() const;

  // Set a new direction for the snake
  void SetDirection(Direction direction);

 private:
  // Vector to store the snake segments (head is at index 0)
  std::vector<Point> segments_;
  
  // Current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_