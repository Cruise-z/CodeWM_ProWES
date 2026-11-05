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
 * @param width The width of the map in cells.
 * @param height The height of the map in cells.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
  if (width <= 0 || height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
}

/**
 * @brief Draws the current game state on the map.
 * 
 * This method should render the map with all game elements (snake, food)
 * at their current positions. In a console-based implementation, this might
 * involve printing characters to represent different elements.
 */
void Map::Draw() const {
  // Create a grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw map boundaries
  for (int i = 0; i < width_; ++i) {
    grid[0][i] = '-';
    grid[height_ - 1][i] = '-';
  }
  for (int i = 0; i < height_; ++i) {
    grid[i][0] = '|';
    grid[i][width_ - 1] = '|';
  }
  
  // Draw inner empty space
  for (int y = 1; y < height_ - 1; ++y) {
    for (int x = 1; x < width_ - 1; ++x) {
      grid[y][x] = ' ';
    }
  }
  
  // Print the grid
  for (const auto& row : grid) {
    for (char cell : row) {
      std::cout << cell;
    }
    std::cout << '\n';
  }
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map in cells.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map in cells.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point The point to check.
 * @return true if the point is within the map boundaries, false otherwise.
 */
bool Map::IsValidPoint(const Point& point) const {
  return (point.first >= 0 && point.first < width_ &&
          point.second >= 0 && point.second < height_);
}