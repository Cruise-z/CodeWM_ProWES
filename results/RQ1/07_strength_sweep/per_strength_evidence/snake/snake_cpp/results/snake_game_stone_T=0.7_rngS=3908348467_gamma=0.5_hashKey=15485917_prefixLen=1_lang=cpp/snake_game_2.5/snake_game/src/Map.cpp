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
    : width_(20),
      height_(20) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(std::int32_t width, std::int32_t height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method could be used to render the map to a display or log
 * its current state for debugging purposes.
 */
void Map::draw() const {
    // In a real implementation, this would render the map to a display
    // For now, we'll just print a simple representation to stdout
    std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return std::int32_t The width of the map.
 */
std::int32_t Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return std::int32_t The height of the map.
 */
std::int32_t Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check.
 * @return bool True if the position is within bounds, false otherwise.
 */
bool Map::is_within_bounds(const std::vector<std::int32_t>& position) const {
    return position[0] >= 0 && position[0] < width_ &&
           position[1] >= 0 && position[1] < height_;
}