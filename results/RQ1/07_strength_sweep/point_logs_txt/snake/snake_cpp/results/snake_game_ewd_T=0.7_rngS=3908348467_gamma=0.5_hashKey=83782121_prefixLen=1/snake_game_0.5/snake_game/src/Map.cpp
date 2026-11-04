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
Map::Map() : width_(20), height_(15) {}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the map in grid units
 * @param height The height of the map in grid units
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the map with all game elements (snake, food) visible.
 * This method would typically output the map to console or a graphics buffer.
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
  std::cout.flush();
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the map in grid units.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the map in grid units.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The (x, y) coordinates to check
 * @return bool True if the position is within the map, false otherwise
 */
bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  const auto& [x, y] = position;
  return x >= 0 && x < width_ && y >= 0 && y < height_;
}