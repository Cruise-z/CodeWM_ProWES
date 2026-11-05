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

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width Width of the game map in cells.
 * @param height Height of the game map in cells.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point The point to check.
 * @return true if the point is within the map, false otherwise.
 */
bool Map::IsWithinBounds(const std::pair<int, int>& point) const {
  return point.first >= 0 && point.first < width_ && 
         point.second >= 0 && point.second < height_;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width in cells.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height in cells.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Draws the game map.
 * 
 * This method would typically render the map to the display.
 * For now, it's a placeholder that can be extended for visualization.
 */
void Map::Draw() const {
  // Placeholder implementation for drawing the map
  // In a real implementation, this would render the map to the display
}