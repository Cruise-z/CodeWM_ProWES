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
 * Initializes the map with specified width and height.
 * 
 * @param width The width of the map in cells.
 * @param height The height of the map in cells.
 */
Map::Map(std::int32_t width, std::int32_t height)
    : width_(width),
      height_(height) {
    // Validate dimensions
    if (width_ <= 0 || height_ <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

/**
 * @brief Draws the game map.
 * 
 * This method outputs the current state of the map to the console.
 * It's primarily used for debugging and visualization purposes.
 */
void Map::Draw() const {
    // Draw top border
    for (std::int32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
    
    // Draw middle section
    for (std::int32_t y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (std::int32_t x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space
        }
        std::cout << "#\n";  // Right border
    }
    
    // Draw bottom border
    for (std::int32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map in cells.
 */
std::int32_t Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map in cells.
 */
std::int32_t Map::GetHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x-coordinate to check.
 * @param y The y-coordinate to check.
 * @return True if the position is within the map boundaries, false otherwise.
 */
bool Map::IsWithinBounds(std::int32_t x, std::int32_t y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}