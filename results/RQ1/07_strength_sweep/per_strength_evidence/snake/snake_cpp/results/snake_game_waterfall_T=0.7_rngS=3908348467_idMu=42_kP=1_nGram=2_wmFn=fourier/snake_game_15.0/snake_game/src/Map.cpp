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
 * @param width Width of the map
 * @param height Height of the map
 */
Map::Map(std::int32_t width, std::int32_t height)
    : width_(width), height_(height) {}

/**
 * @brief Draws the current game map.
 * 
 * This method is responsible for rendering the map to the display.
 * In a terminal-based implementation, this might print the map
 * with appropriate characters to represent the boundaries.
 */
void Map::Draw() const {
    // Draw top border
    for (std::int32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
    
    // Draw middle section with empty space
    for (std::int32_t i = 0; i < height_; ++i) {
        std::cout << "#";
        for (std::int32_t j = 0; j < width_; ++j) {
            std::cout << " ";
        }
        std::cout << "#\n";
    }
    
    // Draw bottom border
    for (std::int32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return True if position is inside the map, false otherwise
 */
bool Map::IsInside(const Point& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return Map width
 */
std::int32_t Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return Map height
 */
std::int32_t Map::GetHeight() const {
    return height_;
}