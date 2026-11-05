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
 * Initializes the game map with default dimensions.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Draws the game map.
 * 
 * Renders the visual representation of the game map, including
 * boundaries and any game elements that need to be displayed.
 */
void Map::draw() {
  // In a full implementation, this would render the map visually
  // For this minimal implementation, we'll just print a simple representation
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
  
  // Draw top boundary
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw middle with empty space
  for (int i = 0; i < height_; ++i) {
    std::cout << "#";
    for (int j = 0; j < width_; ++j) {
      std::cout << " ";
    }
    std::cout << "#" << std::endl;
  }
  
  // Draw bottom boundary
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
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
 * @param position The x,y coordinates to check.
 * @return bool True if the position is inside the map, false otherwise.
 */
bool Map::is_within_boundaries(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}