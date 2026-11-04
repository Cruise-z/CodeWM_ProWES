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

// Define static constants
const int Map::kDefaultWidth = 20;
const int Map::kDefaultHeight = 20;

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
 * This method renders the game map to the screen or output stream.
 * In a headless environment, this might be a no-op or log the map state.
 */
void Map::Draw() const {
  // In a real implementation, this would render the map visually
  // For now, we'll just print a simple representation to stdout
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param pos The position to check
 * @return bool True if the position is within the map, false otherwise
 */
bool Map::IsValidPosition(const Position& pos) const {
  return (pos.first >= 0 && pos.first < width_ && 
          pos.second >= 0 && pos.second < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the game map
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the game map
 */
int Map::GetHeight() const {
  return height_;
}