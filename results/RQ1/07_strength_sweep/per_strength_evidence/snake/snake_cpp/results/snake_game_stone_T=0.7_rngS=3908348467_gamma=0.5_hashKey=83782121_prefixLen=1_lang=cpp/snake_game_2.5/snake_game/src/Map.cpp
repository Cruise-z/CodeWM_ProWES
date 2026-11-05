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
 * Creates a map with standard width and height dimensions.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the map in grid units.
 * @param height The height of the map in grid units.
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draws the game map.
 * 
 * Renders the visual representation of the map, typically for display purposes.
 * In a headless environment, this might be a no-op or log the map state.
 */
void Map::draw() const {
  // In a real implementation, this would render the map visually
  // For now, we'll just print a simple representation to stdout
  std::cout << "Drawing map " << width_ << "x" << height_ << "\n";
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check.
 * @return true if the position is inside the map, false otherwise.
 */
bool Map::is_inside(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the map in grid units.
 */
int Map::get_width() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the map in grid units.
 */
int Map::get_height() const {
  return height_;
}