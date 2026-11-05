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

#ifndef INCLUDE_MAP_H_
#define INCLUDE_MAP_H_

#include <vector>
#include "Snake.h"
#include "Food.h"

// Structure to represent a coordinate point
struct Point {
  int x;
  int y;
  
  // Constructor with default values
  Point(int x = 0, int y = 0) : x(x), y(y) {}
};

class Map {
 public:
  // Constructor
  explicit Map(int width = 20, int height = 20);
  
  // Deleted copy constructor and assignment operator
  Map(const Map&) = delete;
  Map& operator=(const Map&) = delete;
  
  // Draw the map with snake and food
  void Draw(const Snake& snake, const Food& food) const;
  
  // Get the width of the map
  int GetWidth() const;
  
  // Get the height of the map
  int GetHeight() const;
  
  // Check if a point is within the map boundaries
  bool IsWithinBounds(const Point& point) const;
  
  // Check if a point collides with the snake
  bool IsCollisionWithSnake(const Point& point, const Snake& snake) const;

 private:
  // Width of the map
  int width_;
  
  // Height of the map
  int height_;
  
  // Matrix representation of the map
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_