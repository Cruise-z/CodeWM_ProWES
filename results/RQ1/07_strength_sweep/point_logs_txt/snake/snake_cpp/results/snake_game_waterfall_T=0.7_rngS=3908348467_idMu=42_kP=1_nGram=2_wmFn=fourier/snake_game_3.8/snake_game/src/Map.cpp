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

#include "Map.h"
#include <iostream>

// Default constructor with default dimensions (10x10)
Map::Map() : Map(10, 10) {}

// Constructor with custom width and height
Map::Map(int width, int height)
    : width_(width), height_(height) {
  // Initialize the grid with empty spaces
  grid_.resize(height_);
  for (auto& row : grid_) {
    row.resize(width_, '.');
  }
}

// Get the width of the map
int Map::GetWidth() const {
  return width_;
}

// Get the height of the map
int Map::GetHeight() const {
  return height_;
}

// Draw the map (for visualization purposes)
void Map::Draw() const {
  // Print top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << std::endl;
  
  // Print each row of the map
  for (const auto& row : grid_) {
    std::cout << "|";
    for (char cell : row) {
      std::cout << cell;
    }
    std::cout << "|" << std::endl;
  }
  
  // Print bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << std::endl;
}