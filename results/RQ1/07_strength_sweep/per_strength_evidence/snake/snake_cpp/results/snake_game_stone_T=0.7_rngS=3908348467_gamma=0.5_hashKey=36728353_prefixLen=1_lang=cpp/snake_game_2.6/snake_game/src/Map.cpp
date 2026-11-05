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
 * Initializes the map with default dimensions.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method outputs the visual representation of the map to the console,
 * showing the snake, food, and boundaries.
 */
void Map::draw() const {
  // Create a grid to represent the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw boundaries
  for (int i = 0; i < width_; ++i) {
    grid[0][i] = '-';
    grid[height_ - 1][i] = '-';
  }
  for (int i = 0; i < height_; ++i) {
    grid[i][0] = '|';
    grid[i][width_ - 1] = '|';
  }
  
  // Draw the top and bottom borders
  for (int i = 0; i < width_; ++i) {
    grid[0][i] = '-';
    grid[height_ - 1][i] = '-';
  }
  
  // Fill the interior with spaces
  for (int y = 1; y < height_ - 1; ++y) {
    for (int x = 1; x < width_ - 1; ++x) {
      grid[y][x] = ' ';
    }
  }
  
  // Print the grid
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << '\n';
  }
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the map in cells.
 */
int Map::get_width() const {
  return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the map in cells.
 */
int Map::get_height() const {
  return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param pos The position to check.
 * @return true if the position is inside the map, false otherwise.
 */
bool Map::is_within_bounds(const Position& pos) const {
  return (pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_);
}