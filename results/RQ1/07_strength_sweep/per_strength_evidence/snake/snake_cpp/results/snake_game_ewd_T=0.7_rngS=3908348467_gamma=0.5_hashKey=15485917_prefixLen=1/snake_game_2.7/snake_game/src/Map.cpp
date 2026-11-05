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
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width Width of the game map in cells
 * @param height Height of the game map in cells
 */
Map::Map(int16_t width, int16_t height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method could be extended to render the map visually,
 * but for now it's a placeholder for future implementation.
 */
void Map::draw() const {
    // Placeholder implementation - in a real game this would render the map
    // For now, we'll just print a simple representation to stdout
    std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return Width of the map in cells
 */
int16_t Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return Height of the map in cells
 */
int16_t Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position Position to check
 * @return true if position is within map boundaries, false otherwise
 */
bool Map::is_within_bounds(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}