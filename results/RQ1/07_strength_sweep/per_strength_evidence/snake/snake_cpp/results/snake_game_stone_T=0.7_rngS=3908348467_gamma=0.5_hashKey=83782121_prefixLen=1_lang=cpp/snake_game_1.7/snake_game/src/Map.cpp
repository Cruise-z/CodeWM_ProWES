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
 * @brief Constructs a new Map instance.
 * 
 * Initializes the map with default dimensions.
 */
Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {}

/**
 * @brief Draws the game map.
 * 
 * Renders the map boundaries and any game elements on it.
 */
void Map::draw() {
  // Simple ASCII representation of the map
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
 * @brief Gets the width of the map.
 * 
 * @return int The width of the game map
 */
int Map::get_width() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the game map
 */
int Map::get_height() const {
  return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The x,y coordinates to check
 * @return bool True if the position is within bounds, false otherwise
 */
bool Map::is_within_bounds(const std::pair<int, int>& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
}