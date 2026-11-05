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

/**
 * @brief Constructs a new Map object.
 * 
 * Initializes the game map with default dimensions.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Draws the game map.
 * 
 * Renders the game map to the display. This method could be implemented
 * to output the map to console, render to a graphics window, or handle
 * any other form of visualization.
 */
void Map::draw() {
  // In a full implementation, this would draw the actual map
  // For now, it's a placeholder that does nothing
  // This is a headless-friendly implementation
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the game map
 */
int Map::get_width() const {
  return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the game map
 */
int Map::get_height() const {
  return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x-coordinate to check
 * @param y The y-coordinate to check
 * @return bool True if the position is within bounds, false otherwise
 */
bool Map::is_within_bounds(int x, int y) const {
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}