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
 * @param width The width of the game map
 * @param height The height of the game map
 */
Map::Map(int width, int height)
    : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the map.
 * 
 * This method is responsible for rendering the game map,
 * including boundaries and any game elements currently on it.
 * Implementation details are left to the specific renderer.
 */
void Map::Draw() const {
  // In a more complete implementation, this would render the map
  // For now, we'll just print a simple representation
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
  
  // Print top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Print middle rows
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";
    }
    std::cout << "#" << std::endl;
  }
  
  // Print bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the map
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the map
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return true if the position is inside the map, false otherwise
 */
bool Map::IsWithinBounds(const Position& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
}