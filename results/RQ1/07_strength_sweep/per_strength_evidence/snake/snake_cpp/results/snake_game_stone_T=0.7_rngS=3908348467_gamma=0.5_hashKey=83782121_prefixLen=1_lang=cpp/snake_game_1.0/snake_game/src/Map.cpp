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
 * Initializes the map with default dimensions. The map size can be
 * configured through the constructor parameters.
 * 
 * @param width The width of the game map (default: 20)
 * @param height The height of the game map (default: 20)
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draws the game map.
 * 
 * This method renders the game map to the console or other output
 * device. It shows the boundaries of the map and any game elements
 * that need to be displayed.
 */
void Map::Draw() const {
  // Draw top border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  // Draw middle rows
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";
    }
    std::cout << "|" << std::endl;
  }
  
  // Draw bottom border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check (x, y coordinates)
 * @return bool True if the position is within the map, false otherwise
 */
bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the dimensions of the game map.
 * 
 * @return std::pair<int, int> The width and height of the map
 */
std::pair<int, int> Map::GetDimensions() const {
  return {width_, height_};
}