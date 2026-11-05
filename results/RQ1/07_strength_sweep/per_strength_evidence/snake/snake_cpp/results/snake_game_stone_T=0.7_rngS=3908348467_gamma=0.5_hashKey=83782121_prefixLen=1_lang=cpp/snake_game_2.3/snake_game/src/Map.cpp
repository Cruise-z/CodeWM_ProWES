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
 * Initializes the game map with default dimensions.
 */
Map::Map() : dimensions_(kDefaultWidth, kDefaultHeight) {}

/**
 * @brief Draws the current game map.
 * 
 * Renders the game map to the display/console. This method might be
 * implemented differently depending on the rendering backend (console,
 * graphics library, etc.).
 */
void Map::draw() const {
  // For a simple console-based representation,
  // we'll print a grid with boundaries
  const auto [width, height] = dimensions_;
  
  // Print top border
  std::cout << "+";
  for (int i = 0; i < width; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  // Print map contents (empty for now, could be extended to show snake/food)
  for (int y = 0; y < height; ++y) {
    std::cout << "|";
    for (int x = 0; x < width; ++x) {
      std::cout << " ";
    }
    std::cout << "|" << std::endl;
  }
  
  // Print bottom border
  std::cout << "+";
  for (int i = 0; i < width; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}

/**
 * @brief Gets the dimensions of the game map.
 * 
 * @return Dimensions The width and height of the game map
 */
Map::Dimensions Map::get_dimensions() const {
  return dimensions_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return bool True if the position is within the map, false otherwise
 */
bool Map::is_within_boundaries(const Position& position) const {
  const auto [x, y] = position;
  const auto [width, height] = dimensions_;
  
  return (x >= 0 && x < width && y >= 0 && y < height);
}

/**
 * @brief Checks if a given position collides with the map boundary.
 * 
 * @param position The position to check
 * @return bool True if the position collides with the boundary, false otherwise
 */
bool Map::is_boundary_collision(const Position& position) const {
  const auto [x, y] = position;
  const auto [width, height] = dimensions_;
  
  return (x < 0 || x >= width || y < 0 || y >= height);
}