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

// Define a simple Point structure for coordinates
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
  // Constructor initializes snake with default position
  Snake();
  
  // Move the snake in the specified direction
  void Move(const std::pair<int, int>& direction);
  
  // Grow the snake by adding a new segment at the tail
  void Grow();
  
  // Get current snake head position
  Point GetHeadPosition() const;
  
  // Get current snake body segments
  const std::vector<Point>& GetBody() const;
  
  // Check if snake collides with itself
  bool CheckSelfCollision() const;
  
  // Set snake head position (for testing purposes)
  void SetHeadPosition(const Point& pos);

 private:
  // Snake body segments including head
  std::vector<Point> body_;
  
  // Direction of movement (dx, dy)
  std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_