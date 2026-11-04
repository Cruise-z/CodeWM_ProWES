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
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Initializes the game map with default width and height values.
 */
Map::Map() : width_(kDefaultWidth_), height_(kDefaultHeight_) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the game map to the display/output. This could involve
 * printing characters to console, updating a graphical interface,
 * or any other form of visualization.
 */
void Map::draw() {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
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
        std::cout << "#\n";  // Right border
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
 * Validates whether a specified x,y coordinate pair falls within
 * the valid playing area of the map.
 * 
 * @param x The x coordinate to check
 * @param y The y coordinate to check
 * @return true if the position is within bounds
 * @return false if the position is outside the map boundaries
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