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

// Static constant definitions
const int Map::kDefaultWidth_ = 20;
const int Map::kDefaultHeight_ = 20;

/**
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Initializes the map with a standard size of 20x20 cells.
 */
Map::Map() : width_(kDefaultWidth_), height_(kDefaultHeight_) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the map in cells.
 * @param height The height of the map in cells.
 */
Map::Map(int width, int height) : width_(width), height_(height) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method outputs the visual representation of the map to the console.
 * It shows the boundaries and any game elements such as the snake and food.
 */
void Map::Draw() const {
  // Create a 2D grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw boundaries
  for (int x = 0; x < width_; ++x) {
    grid[0][x] = '#';  // Top boundary
    grid[height_ - 1][x] = '#';  // Bottom boundary
  }
  for (int y = 0; y < height_; ++y) {
    grid[y][0] = '#';  // Left boundary
    grid[y][width_ - 1] = '#';  // Right boundary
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
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x-coordinate to check.
 * @param y The y-coordinate to check.
 * @return bool True if the position is within the map, false otherwise.
 */
bool Map::IsValidPosition(int x, int y) const {
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the map in cells.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the map in cells.
 */
int Map::GetHeight() const {
  return height_;
}