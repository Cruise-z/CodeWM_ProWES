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
 * Creates a map with standard dimensions suitable for a typical Snake game.
 */
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the map in cells
 * @param height The height of the map in cells
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method renders the map, typically for display purposes.
 * In a headless environment, this might be a no-op or log the state.
 */
void Map::Draw() const {
  // In a real implementation, this would render the map
  // For now, we'll just print a simple representation
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param pos The position to check
 * @return true if the position is within the map boundaries
 * @return false otherwise
 */
bool Map::IsWithinBounds(const Position& pos) const {
  return pos.first >= 0 && pos.first < width_ && pos.second >= 0 && pos.second < height_;
}

/**
 * @brief Gets the dimensions of the map.
 * 
 * @return std::pair<int, int> The width and height of the map
 */
std::pair<int, int> Map::GetDimensions() const {
  return {width_, height_};
}