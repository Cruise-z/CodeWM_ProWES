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
 * Initializes the game map with standard width and height values.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Draws the game map.
 * 
 * Renders the visual representation of the game map, including
 * boundaries and any static elements.
 */
void Map::draw() {
  // Draw top border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  // Draw middle section
  for (int i = 0; i < height_; ++i) {
    std::cout << "|";
    for (int j = 0; j < width_; ++j) {
      std::cout << " ";
    }
    std::cout << "|" << std::endl;
  }
  
  // Draw bottom border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Determines whether a specified coordinate pair lies within the
 * playable area of the game map.
 * 
 * @param position The x,y coordinates to check
 * @return bool True if the position is valid, false otherwise
 */
bool Map::is_within_boundaries(const std::pair<int, int>& position) const {
  const auto& [x, y] = position;
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the map in cells
 */
int Map::get_width() const {
  return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the map in cells
 */
int Map::get_height() const {
  return height_;
}