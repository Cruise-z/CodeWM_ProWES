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
 * @brief Construct a new Map object.
 *
 * Initializes the map with default dimensions.
 */
Map::Map() {}

/**
 * @brief Draw the game map.
 *
 * Renders the current state of the game map, including boundaries.
 */
void Map::Draw() {
  // In a real implementation, this would render the map
  // For now, we'll just print a simple representation
  std::cout << "Drawing map with dimensions " << kWidth << "x" << kHeight << std::endl;
}

/**
 * @brief Check if a position is within map boundaries.
 *
 * @param x The x-coordinate to check.
 * @param y The y-coordinate to check.
 * @return true If the position is within the map boundaries.
 * @return false If the position is outside the map boundaries.
 */
bool Map::IsWithinBoundaries(int x, int y) const {
  return (x >= 0 && x < kWidth && y >= 0 && y < kHeight);
}