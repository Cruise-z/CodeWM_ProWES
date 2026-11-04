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
 * @brief Construct a new Map object.
 * 
 * Initializes the game map with default dimensions.
 */
Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {}

/**
 * @brief Draw the current game state.
 * 
 * Renders the game map, including boundaries and any game elements.
 * This is a placeholder for rendering functionality.
 */
void Map::draw() const {
  // Simple ASCII representation of the map
  // In a real implementation, this might use a graphics library
  std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
  std::cout << "Drawing game elements..." << std::endl;
}

/**
 * @brief Get the width of the map.
 * 
 * @return int The width of the game map.
 */
int Map::get_width() const {
  return width_;
}

/**
 * @brief Get the height of the map.
 * 
 * @return int The height of the game map.
 */
int Map::get_height() const {
  return height_;
}

/**
 * @brief Check if a given position is within the map boundaries.
 * 
 * @param position The position to check.
 * @return true if the position is within the map, false otherwise.
 */
bool Map::is_within_bounds(const std::pair<int, int>& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
}