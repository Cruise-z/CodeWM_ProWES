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
 * Initializes the map with default dimensions (20x20).
 */
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Constructs a new Map instance with custom dimensions.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(size_t width, size_t height) : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the map.
 * 
 * This method could be used to render the map to a console or
 * graphical interface. Currently, it's a placeholder for future
 * implementation.
 */
void Map::Draw() const {
  // In a more complete implementation, this would draw the map
  // For now, we just print a simple representation
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check.
 * @return true if the position is inside the map, false otherwise.
 */
bool Map::IsWithinBounds(const Position& position) const {
  return (position.first >= 0 && position.first < static_cast<int>(width_) &&
          position.second >= 0 && position.second < static_cast<int>(height_));
}

/**
 * @brief Gets the dimensions of the map.
 * 
 * @return A pair representing the width and height of the map.
 */
Map::Dimension Map::GetDimensions() const {
  return {width_, height_};
}