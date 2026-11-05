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
 * Creates a game map with default width and height. The default
 * dimensions are 20x20 grid cells.
 */
Map::Map()
    : width_(20),
      height_(20) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * Creates a game map with the given width and height in grid cells.
 * 
 * @param width Width of the map in grid cells
 * @param height Height of the map in grid cells
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the game map.
 * 
 * Renders the visual representation of the game map. This could
 * involve printing to console, updating a graphical display, or
 * other visualization methods depending on the implementation.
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
    std::cout << std::endl;
    
    // Draw map contents
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space
        }
        
        std::cout << "#" << std::endl;  // Right border
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * Returns the number of grid cells along the width of the map.
 * 
 * @return int The width of the map
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * Returns the number of grid cells along the height of the map.
 * 
 * @return int The height of the map
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Determines whether the specified coordinates are valid positions
 * within the current map dimensions.
 * 
 * @param x X coordinate to check
 * @param y Y coordinate to check
 * @return true if the position is within bounds, false otherwise
 */
bool Map::is_within_bounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}