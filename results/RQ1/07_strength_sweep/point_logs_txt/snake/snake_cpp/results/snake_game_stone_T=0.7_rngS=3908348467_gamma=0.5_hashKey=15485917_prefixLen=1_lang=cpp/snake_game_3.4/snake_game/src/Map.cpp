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
 * @param width The width of the map.
 * @param height The height of the map.
 */
Map::Map(int width, int height)
    : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the map.
 * 
 * This method could be used to render the map to a console or
 * graphical interface. Currently, it's a placeholder for future
 * rendering implementation.
 */
void Map::Draw() const {
  // In a real implementation, this would draw the map to a console or GUI
  // For now, we'll just print a simple representation
  std::cout << "Map dimensions: " << width_ << " x " << height_ << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check.
 * @return bool True if the position is within bounds, false otherwise.
 */
bool Map::IsWithinBounds(const Position& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the map.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the map.
 */
int Map::GetHeight() const {
  return height_;
}