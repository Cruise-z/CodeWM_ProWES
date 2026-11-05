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
 * Initializes the map with specified width and height dimensions.
 * 
 * @param width The width of the map in grid cells.
 * @param height The height of the map in grid cells.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method renders the map, typically for visualization purposes.
 * In a headless environment, this might be a no-op or log the map state.
 */
void Map::draw() const {
  // Create a simple ASCII representation of the map
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      // Print a border around the map
      if (x == 0 || y == 0 || x == width_ - 1 || y == height_ - 1) {
        std::cout << "#";
      } else {
        std::cout << ".";
      }
    }
    std::cout << "\n";
  }
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Validates whether a specified position falls within the valid range
 * of the map dimensions.
 * 
 * @param position The position to check.
 * @return true if the position is valid, false otherwise.
 */
bool Map::is_valid_position(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map in grid cells.
 */
int Map::get_width() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map in grid cells.
 */
int Map::get_height() const {
  return height_;
}