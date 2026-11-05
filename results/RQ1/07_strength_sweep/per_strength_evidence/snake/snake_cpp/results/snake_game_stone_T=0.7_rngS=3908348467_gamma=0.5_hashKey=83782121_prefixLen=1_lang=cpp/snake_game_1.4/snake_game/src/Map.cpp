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
 * Initializes the game map with default dimensions.
 */
Map::Map()
    : dimensions_(kDefaultWidth, kDefaultHeight) {
}

/**
 * @brief Draws the current game map.
 * 
 * This method renders the game map to the display, showing boundaries
 * and potentially other visual elements.
 */
void Map::Draw() {
  // Clear screen (platform-specific)
  #ifdef _WIN32
      system("cls");
  #else
      system("clear");
  #endif
  
  // Draw top border
  std::cout << "+";
  for (int i = 0; i < dimensions_.first; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  // Draw middle section
  for (int i = 0; i < dimensions_.second; ++i) {
    std::cout << "|";
    for (int j = 0; j < dimensions_.first; ++j) {
      std::cout << " ";
    }
    std::cout << "|" << std::endl;
  }
  
  // Draw bottom border
  std::cout << "+";
  for (int i = 0; i < dimensions_.first; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}

/**
 * @brief Gets the dimensions of the game map.
 * 
 * @return Dimensions The width and height of the game map
 */
Map::Dimensions Map::GetDimensions() const {
  return dimensions_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param pos The position to check
 * @return bool True if the position is inside the map, false otherwise
 */
bool Map::IsInsideMap(const Position& pos) const {
  return (pos.first >= 0 && pos.first < dimensions_.first &&
          pos.second >= 0 && pos.second < dimensions_.second);
}