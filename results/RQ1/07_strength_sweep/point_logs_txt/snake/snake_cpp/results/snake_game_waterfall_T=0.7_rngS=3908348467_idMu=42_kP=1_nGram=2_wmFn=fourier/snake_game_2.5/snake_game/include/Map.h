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

// Direction represents the four possible directions the snake can move
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

// Position represents a coordinate on the game map
struct Position {
  int x;
  int y;
  
  // Default constructor
  Position() : x(0), y(0) {}
  
  // Constructor with explicit values
  Position(int x_val, int y_val) : x(x_val), y(y_val) {}
};

class Map {
 public:
  // Constructor that initializes the map with given width and height
  explicit Map(int width, int height);
  
  // Default destructor
  ~Map() = default;
  
  // Deleted copy constructor
  Map(const Map&) = delete;
  
  // Deleted assignment operator
  Map& operator=(const Map&) = delete;
  
  // Get the width of the map
  int GetWidth() const;
  
  // Get the height of the map
  int GetHeight() const;
  
  // Check if a position is within the bounds of the map
  bool IsWithinBounds(const Position& pos) const;
  
  // Draw the map (for visualization purposes)
  void Draw() const;

 private:
  // Width of the map
  int width_;
  
  // Height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_