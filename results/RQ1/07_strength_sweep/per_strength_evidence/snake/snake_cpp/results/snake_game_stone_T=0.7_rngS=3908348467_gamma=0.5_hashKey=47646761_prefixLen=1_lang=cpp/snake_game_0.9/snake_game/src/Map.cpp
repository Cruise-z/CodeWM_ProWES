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
#include <vector>

/**
 * @brief Constructs a new Map instance.
 * 
 * @param width The width of the map in grid cells.
 * @param height The height of the map in grid cells.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
  // Initialize the grid with empty spaces
  grid_.resize(height_);
  for (int i = 0; i < height_; ++i) {
    grid_[i].resize(width_, ' ');
  }
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method outputs the map to the console, showing the snake, food,
 * and boundaries. In a more advanced implementation, this could render
 * to a graphical display.
 */
void Map::Draw() const {
  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw map content
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << grid_[y][x];
    }
    std::cout << "#";  // Right border
    std::cout << std::endl;
  }
  
  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map in grid cells.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map in grid cells.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point The point to check.
 * @return true if the point is within the map, false otherwise.
 */
bool Map::IsWithinBounds(const Point& point) const {
  return (point.first >= 0 && point.first < width_ &&
          point.second >= 0 && point.second < height_);
}