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
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Construct a new Map object with specified dimensions.
 *
 * @param width The width of the map.
 * @param height The height of the map.
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draw the game map.
 *
 * Renders the map to the display or output stream.
 */
void Map::Draw() const {
  // Simple ASCII representation of the map
  std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
  // In a more complex implementation, this might draw the actual game board
  // with snake, food, etc.
}

/**
 * @brief Get the width of the map.
 *
 * @return int The width of the map.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Get the height of the map.
 *
 * @return int The height of the map.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Check if a given position is within the map boundaries.
 *
 * @param x The x coordinate to check.
 * @param y The y coordinate to check.
 * @return true if the position is within the map boundaries.
 * @return false if the position is outside the map boundaries.
 */
bool Map::IsWithinBounds(int x, int y) const {
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}