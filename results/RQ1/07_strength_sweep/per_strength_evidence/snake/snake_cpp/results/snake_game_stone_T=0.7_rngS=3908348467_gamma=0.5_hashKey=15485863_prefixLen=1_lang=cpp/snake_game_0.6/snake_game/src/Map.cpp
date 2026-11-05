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
 * @brief Constructs a new Map object.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(std::int32_t width, std::int32_t height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the game map.
 * 
 * This method can be used to render the map or perform any
 * visualization-related operations.
 */
void Map::draw() const {
    // Simple ASCII representation of the map
    // Top border
    for (std::int32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Map content
    for (std::int32_t y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (std::int32_t x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space
        }
        std::cout << "#" << std::endl;  // Right border
    }
    
    // Bottom border
    for (std::int32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check.
 * @return true if the position is within the map, false otherwise.
 */
bool Map::is_within_bounds(const std::vector<std::int32_t>& position) const {
    return (position[0] >= 0 && position[0] < width_ &&
            position[1] >= 0 && position[1] < height_);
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