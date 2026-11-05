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
 * @brief Constructs a new Map object with specified dimensions.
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
 * This method outputs the current state of the game map to the console.
 * In a more complete implementation, this might interface with a graphics library.
 */
void Map::draw() const {
    // Draw top border
    for (std::int32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw middle section
    for (std::int32_t y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (std::int32_t x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space
        }
        std::cout << "#" << std::endl;  // Right border
    }
    
    // Draw bottom border
    for (std::int32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the game map.
 */
std::int32_t Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the game map.
 */
std::int32_t Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x-coordinate to check.
 * @param y The y-coordinate to check.
 * @return true if the position is within the map boundaries, false otherwise.
 */
bool Map::is_within_bounds(std::int32_t x, std::int32_t y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}