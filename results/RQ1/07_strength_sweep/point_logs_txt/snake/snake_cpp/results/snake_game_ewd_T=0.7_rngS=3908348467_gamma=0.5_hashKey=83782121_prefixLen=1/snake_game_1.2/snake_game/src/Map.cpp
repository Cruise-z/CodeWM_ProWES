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
 * Creates a map with standard dimensions of 20x20 cells.
 */
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * Creates a map with custom width and height dimensions.
 * 
 * @param width The width of the map in cells
 * @param height The height of the map in cells
 */
Map::Map(int width, int height)
    : width_(width > 0 ? width : 20),
      height_(height > 0 ? height : 20) {}

/**
 * @brief Draws the game map.
 * 
 * Renders the visual representation of the game map. This could involve
 * printing to console or updating a graphical display.
 */
void Map::Draw() const {
  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << "\n";
  
  // Draw middle rows
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";  // Empty space
    }
    std::cout << "#\n";  // Right border
  }
  
  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << "\n";
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Determines whether a cell position is valid (within the map dimensions).
 * 
 * @param position The position to check
 * @return true if the position is within bounds, false otherwise
 */
bool Map::IsValidPosition(const Position& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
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