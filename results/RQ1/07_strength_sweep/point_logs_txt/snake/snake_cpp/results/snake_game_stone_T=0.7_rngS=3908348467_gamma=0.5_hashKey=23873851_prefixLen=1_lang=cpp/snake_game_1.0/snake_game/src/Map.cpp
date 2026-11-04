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
 * Initializes the map with standard width and height values.
 */
Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {
}

/**
 * @brief Draws the current game map.
 * 
 * This method renders the game map, typically for visualization
 * purposes. In a headless environment, this might be a no-op.
 */
void Map::Draw() const {
  // In a real implementation, this would draw the map to screen
  // For now, we'll just print a simple representation
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the map in grid units.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the map in grid units.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The (x, y) coordinates to check.
 * @return bool True if the position is valid, false otherwise.
 */
bool Map::IsValidPosition(const std::pair<int, int>& position) const {
  const auto& [x, y] = position;
  return x >= 0 && x < width_ && y >= 0 && y < height_;
}