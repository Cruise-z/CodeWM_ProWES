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
#include <iostream>

// Forward declaration to avoid circular dependency
struct Position {
  int x;
  int y;
  
  // Default constructor
  Position() : x(0), y(0) {}
  
  // Parameterized constructor
  Position(int x, int y) : x(x), y(y) {}
};

class Map {
 public:
  // Constructor initializes the map with given dimensions
  explicit Map(int width = 20, int height = 20);

  // Draw the map with current game elements
  void Draw() const;

  // Get the width of the map
  int GetWidth() const;

  // Get the height of the map
  int GetHeight() const;

  // Check if a position is within the map boundaries
  bool IsWithinBounds(const Position& pos) const;

 private:
  // Map dimensions
  int width_;
  int height_;
  
  // Map representation (2D grid)
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_