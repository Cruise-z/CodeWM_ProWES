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

// Define a simple Point structure to represent coordinates
struct Point {
  int x;
  int y;
  
  // Default constructor
  Point() : x(0), y(0) {}
  
  // Parameterized constructor
  Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

class Snake {
 public:
  // Constructor initializes snake with default position and length
  Snake();
  
  // Move the snake in the current direction
  void move();
  
  // Grow the snake by adding a new segment at the tail
  void grow();
  
  // Set the snake's position (for testing purposes)
  void set_position(const Point& pos);
  
  // Get the snake's current position (head position)
  Point get_head_position() const;
  
  // Get the snake's length
  size_t get_length() const;

 private:
  // Snake body segments represented as points
  std::vector<Point> body_;
  
  // Current direction of movement (1 = right, -1 = left, 2 = down, -2 = up)
  int direction_;
};

}  // namespace snake_game

#endif  // INCLUDE_SNAKE_H_