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
 * Initializes the map with standard dimensions (20x20).
 */
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the map in cells
 * @param height The height of the map in cells
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method renders the map to the display/console. The actual
 * implementation depends on the rendering system being used.
 */
void Map::Draw() const {
  // Create a simple ASCII representation of the map
  // Top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Map content
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";  // Empty space for now
    }
    std::cout << "#";  // Right border
    std::cout << std::endl;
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
 * @param position The (x, y) coordinates to check
 * @return bool True if the position is within the map, false otherwise
 */
bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the map in cells
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the map in cells
 */
int Map::GetHeight() const {
  return height_;
}