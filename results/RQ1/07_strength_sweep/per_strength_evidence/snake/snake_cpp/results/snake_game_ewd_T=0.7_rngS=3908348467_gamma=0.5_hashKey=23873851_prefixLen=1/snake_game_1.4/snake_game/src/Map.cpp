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
 * Initializes the map with default dimensions.
 */
Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {}

/**
 * @brief Draws the current game map.
 * 
 * This method could be used to render the map to a display or log its state.
 * For a headless implementation, this might simply output debug information.
 */
void Map::draw() {
    // For a headless implementation, we'll just print a simple representation
    std::cout << "Map dimensions: " << width_ << "x" << height_ << "\n";
    // In a full implementation, this would draw the actual game board
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x-coordinate to check
 * @param y The y-coordinate to check
 * @return bool True if the position is within bounds, false otherwise
 */
bool Map::is_within_bounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the map in cells
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the map in cells
 */
int Map::get_height() const {
    return height_;
}