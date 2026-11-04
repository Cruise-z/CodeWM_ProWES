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
 * Initializes the map with specified dimensions.
 * 
 * @param width The width of the map
 * @param height The height of the map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method would typically render the map to the screen or some
 * other output medium. For now, it's a placeholder.
 */
void Map::draw() const {
  // Placeholder implementation for drawing the map
  // In a real implementation, this would render the map to screen
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map
 */
int Map::getWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map
 */
int Map::getHeight() const {
  return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param pos The position to check
 * @return true if the position is valid, false otherwise
 */
bool Map::isValidPosition(const Position& pos) const {
  return (pos.first >= 0 && pos.first < width_ && 
          pos.second >= 0 && pos.second < height_);
}