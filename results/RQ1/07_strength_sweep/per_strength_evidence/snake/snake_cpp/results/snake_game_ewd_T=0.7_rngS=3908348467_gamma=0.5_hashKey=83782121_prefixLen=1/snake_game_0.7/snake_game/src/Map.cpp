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
 * Creates a game map with standard width and height.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * Creates a game map with custom width and height.
 * 
 * @param width Width of the map in cells
 * @param height Height of the map in cells
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the game map to the console or other output device.
 * This method is typically called each frame to update the display.
 */
void Map::Draw() const {
  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw map content
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";  // Empty space
    }
    std::cout << "#" << std::endl;  // Right border
  }
  
  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the map in cells.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the map in cells.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x X coordinate to check
 * @param y Y coordinate to check
 * @return bool True if position is valid, false otherwise
 */
bool Map::IsValidPosition(int x, int y) const {
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position Position to check as [x, y] vector
 * @return bool True if position is valid, false otherwise
 */
bool Map::IsValidPosition(const std::vector<int>& position) const {
  if (position.size() < 2) {
    return false;
  }
  return IsValidPosition(position[0], position[1]);
}