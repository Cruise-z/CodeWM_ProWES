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

// Structure representing a 2D coordinate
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
  // Constructs a new map with specified width and height
  explicit Map(int width = 20, int height = 20);
  
  // Draws the current game map with snake and food
  void Draw(const Snake& snake, const Food& food) const;
  
  // Checks if the given position is within map boundaries
  bool IsWithinBounds(const Position& position) const;
  
  // Checks if the given position collides with snake body
  bool IsCollisionWithSnake(const Position& position, const Snake& snake) const;
  
  // Gets the width of the map
  int GetWidth() const;
  
  // Gets the height of the map
  int GetHeight() const;

 private:
  // Map dimensions
  int width_;
  int height_;
  
  // Map representation (for drawing purposes)
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_