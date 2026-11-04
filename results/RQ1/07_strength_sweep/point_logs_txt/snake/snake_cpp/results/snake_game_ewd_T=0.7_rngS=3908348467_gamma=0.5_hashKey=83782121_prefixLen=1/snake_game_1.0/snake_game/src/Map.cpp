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

/**
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Creates a map with standard width and height suitable for a typical
 * snake game setup.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Draws the current game map.
 * 
 * This method renders the map to the display or output stream.
 * In a console-based implementation, this might print the map characters.
 */
void Map::Draw() const {
  // Create a simple ASCII representation of the map
  // Top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Map interior
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";  // Empty space
    }
    std::cout << "#" << std::endl;  // Right border
  }
  
  // Bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The (x, y) coordinates to check.
 * @return bool True if the position is valid (within boundaries), false otherwise.
 */
bool Map::IsValidPosition(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the game map in cells.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the game map in cells.
 */
int Map::GetHeight() const {
  return height_;
}