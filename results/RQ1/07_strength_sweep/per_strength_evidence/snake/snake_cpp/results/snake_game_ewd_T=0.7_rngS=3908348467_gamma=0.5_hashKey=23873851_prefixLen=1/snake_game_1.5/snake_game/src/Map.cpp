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
 * @param width The width of the map in grid units
 * @param height The height of the map in grid units
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method renders the map, including boundaries and any game elements
 * that need to be displayed. In a console-based implementation, this might
 * print characters representing different elements.
 */
void Map::draw() const {
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
    
    // Draw middle section
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space
        }
        
        std::cout << "#\n";  // Right border and newline
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return true if the position is valid (within map boundaries), false otherwise
 */
bool Map::is_valid_position(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width in grid units
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height in grid units
 */
int Map::get_height() const {
    return height_;
}