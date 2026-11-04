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

// Forward declaration to avoid circular dependency
struct Position;

class Map {
 public:
  // Default constructor - creates a map with default dimensions (10x10)
  Map();

  // Constructor with custom width and height
  Map(int width, int height);

  // Deleted copy constructor
  Map(const Map&) = delete;

  // Deleted assignment operator
  Map& operator=(const Map&) = delete;

  // Draw the map (for visualization purposes)
  void Draw() const;

  // Get the width of the map
  int GetWidth() const;

  // Get the height of the map
  int GetHeight() const;

  // Check if a position is within the map boundaries
  bool IsWithinBounds(const Position& position) const;

 private:
  int width_;
  int height_;
};

// Position structure to represent coordinates
struct Position {
  int x;
  int y;
  
  // Default constructor
  Position() : x(0), y(0) {}
  
  // Constructor with explicit coordinates
  Position(int x, int y) : x(x), y(y) {}
  
  // Equality operator for comparing positions
  bool operator==(const Position& other) const {
    return x == other.x && y == other.y;
  }
};

#endif  // INCLUDE_MAP_H_