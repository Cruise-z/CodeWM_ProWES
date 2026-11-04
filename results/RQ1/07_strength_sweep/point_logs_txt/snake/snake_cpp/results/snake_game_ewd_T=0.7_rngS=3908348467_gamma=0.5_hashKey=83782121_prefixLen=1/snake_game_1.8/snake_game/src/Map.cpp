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
 * Creates a game map with default width and height values.
 */
Map::Map() : width_(10), height_(10) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * Creates a game map with the given width and height.
 * 
 * @param width The width of the game map
 * @param height The height of the game map
 */
Map::Map(int width, int height) : width_(width), height_(height) {
}

/**
 * @brief Draws the current game map state.
 * 
 * Renders the game map to the display, including boundaries and any
 * visible game elements like the snake and food.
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
    
    // Draw middle section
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
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the game map in cells
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the game map in cells
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x-coordinate to check
 * @param y The y-coordinate to check
 * @return bool True if the position is within the map boundaries, false otherwise
 */
bool Map::is_within_bounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Checks if a given position collides with the map boundaries.
 * 
 * @param x The x-coordinate to check
 * @param y The y-coordinate to check
 * @return bool True if the position is outside the map boundaries, false otherwise
 */
bool Map::is_boundary_collision(int x, int y) const {
    return !is_within_bounds(x, y);
}