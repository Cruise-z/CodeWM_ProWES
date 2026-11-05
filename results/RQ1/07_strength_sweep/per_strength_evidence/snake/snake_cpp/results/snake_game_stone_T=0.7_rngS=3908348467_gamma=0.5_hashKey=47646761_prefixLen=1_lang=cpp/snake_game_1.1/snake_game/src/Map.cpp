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
 * This method can be used to visualize the game state, including
 * snake positions, food positions, and boundaries.
 */
void Map::Draw() const {
  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw map content with left and right borders
  for (int i = 0; i < height_; ++i) {
    std::cout << "#";
    for (int j = 0; j < width_; ++j) {
      std::cout << grid_[i][j];
    }
    std::cout << "#" << std::endl;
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
 * @return True if the point is within the map boundaries, false otherwise.
 */
bool Map::IsWithinBounds(const Point& point) const {
  return (point.first >= 0 && point.first < height_ &&
          point.second >= 0 && point.second < width_);
}