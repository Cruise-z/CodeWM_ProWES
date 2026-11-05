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
 * Creates a map with default width and height of 20 units.
 */
Map::Map()
    : width_(20),
      height_(20) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the map in units
 * @param height The height of the map in units
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the game map.
 * 
 * This method outputs the current state of the map to the console.
 * In a more complex implementation, this could render graphics or
 * update a display buffer.
 */
void Map::Draw() const {
  // Create a simple ASCII representation of the map
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      // Print border
      if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
        std::cout << "#";
      } else {
        std::cout << " ";
      }
    }
    std::cout << "\n";
  }
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the map in units
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the map in units
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x-coordinate to check
 * @param y The y-coordinate to check
 * @return bool True if the position is within the map, false otherwise
 */
bool Map::IsWithinBounds(int x, int y) const {
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}