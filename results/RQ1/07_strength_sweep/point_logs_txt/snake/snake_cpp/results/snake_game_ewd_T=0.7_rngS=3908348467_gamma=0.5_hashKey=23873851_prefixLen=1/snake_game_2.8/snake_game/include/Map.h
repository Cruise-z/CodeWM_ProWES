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

class Map {
 public:
  // Constructor initializes map with default dimensions
  Map();
  
  // Draw the game map (for visualization purposes)
  void draw() const;
  
  // Get the width of the map
  int get_width() const;
  
  // Get the height of the map
  int get_height() const;
  
  // Check if a point is within map boundaries
  bool is_within_bounds(const Point& point) const;
  
  // Check if a point collides with map boundaries
  bool is_boundary_collision(const Point& point) const;

 private:
  // Map dimensions
  static const int kDefaultWidth = 20;
  static const int kDefaultHeight = 20;
  
  // Width of the map
  int width_;
  
  // Height of the map
  int height_;
};

}  // namespace snake_game

#endif  // INCLUDE_MAP_H_