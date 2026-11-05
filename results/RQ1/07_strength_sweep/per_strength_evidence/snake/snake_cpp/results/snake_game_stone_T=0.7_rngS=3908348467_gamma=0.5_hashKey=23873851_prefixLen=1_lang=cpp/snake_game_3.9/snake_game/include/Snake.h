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
  // Constructor initializes snake with default length and position
  Snake();
  
  // Move the snake in the current direction
  void move();
  
  // Grow the snake by adding a segment at the tail
  void grow();
  
  // Set the snake's position (head position)
  void set_position(const Point& pos);
  
  // Get the snake's head position
  Point get_head_position() const;
  
  // Get the snake's current length
  size_t get_length() const;
  
  // Get the snake's body segments
  const std::vector<Point>& get_body() const;
  
  // Set the snake's movement direction
  void set_direction(const Point& dir);
  
  // Get the snake's current movement direction
  Point get_direction() const;

 private:
  // Snake body segments, where index 0 is the head
  std::vector<Point> body_;
  
  // Current movement direction
  Point direction_;
  
  // Default initial length of the snake
  static constexpr size_t kDefaultLength = 3;
  
  // Default initial position of the snake
  static constexpr Point kDefaultPosition{5, 5};
  
  // Default initial direction of the snake
  static constexpr Point kDefaultDirection{0, 1};
};

#endif  // INCLUDE_SNAKE_H_