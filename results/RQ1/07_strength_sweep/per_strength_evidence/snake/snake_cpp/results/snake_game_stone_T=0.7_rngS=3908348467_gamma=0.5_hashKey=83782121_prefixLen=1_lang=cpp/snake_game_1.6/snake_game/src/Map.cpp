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

// Static constant definitions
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
 * Renders the game map to the display, showing boundaries and any
 * relevant game elements. In a console-based implementation, this might
 * print characters to represent the map.
 */
void Map::Draw() const {
  // Draw top border
  for (int i = 0; i < dimensions_.first + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw middle section
  for (int y = 0; y < dimensions_.second; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < dimensions_.first; ++x) {
      std::cout << " ";  // Empty space
    }
    std::cout << "#" << std::endl;  // Right border
  }
  
  // Draw bottom border
  for (int i = 0; i < dimensions_.first + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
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
 * @param position The position to check
 * @return true if the position is inside the map, false otherwise
 */
bool Map::IsWithinBounds(const Position& position) const {
  return (position.first >= 0 && position.first < dimensions_.first &&
          position.second >= 0 && position.second < dimensions_.second);
}

/**
 * @brief Checks if a given position is occupied by the snake.
 * 
 * @param position The position to check
 * @return true if the position is occupied by the snake, false otherwise
 */
bool Map::IsSnakeOccupying(const Position& position) const {
  // In a full implementation, this would check against the actual snake body
  // For now, we return false as a placeholder
  return false;
}

/**
 * @brief Checks if a given position is occupied by food.
 * 
 * @param position The position to check
 * @return true if the position is occupied by food, false otherwise
 */
bool Map::IsFoodOccupying(const Position& position) const {
  // In a full implementation, this would check against the actual food position
  // For now, we return false as a placeholder
  return false;
}