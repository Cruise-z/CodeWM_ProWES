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
 * Initializes the game map with standard dimensions (20x20).
 */
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the game map in cells
 * @param height The height of the game map in cells
 */
Map::Map(size_t width, size_t height) : width_(width), height_(height) {}

/**
 * @brief Draws the current game map.
 * 
 * Renders the game map to the display. This could involve printing
 * characters to console or updating a graphical interface.
 */
void Map::Draw() const {
  // Create a simple ASCII representation of the map
  // Top border
  std::cout << "+";
  for (size_t i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  // Map content
  for (size_t y = 0; y < height_; ++y) {
    std::cout << "|";
    for (size_t x = 0; x < width_; ++x) {
      std::cout << " ";
    }
    std::cout << "|" << std::endl;
  }
  
  // Bottom border
  std::cout << "+";
  for (size_t i = 0; i < width_; ++i) {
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
  return {width_, height_};
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return true If the position is within the map boundaries
 * @return false If the position is outside the map boundaries
 */
bool Map::IsWithinBounds(const Position& position) const {
  return (position.first >= 0 && 
          position.first < static_cast<int>(width_) &&
          position.second >= 0 && 
          position.second < static_cast<int>(height_));
}