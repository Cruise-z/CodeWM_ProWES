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
 * Creates a map with default width and height. The default dimensions
 * are suitable for a standard game setup.
 */
Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * Creates a map with the given width and height. These dimensions
 * define the playable area of the game.
 * 
 * @param width The width of the game map in grid cells
 * @param height The height of the game map in grid cells
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current game state on the map.
 * 
 * Renders the game elements (snake, food) on the map. This method
 * would typically be called during the game loop to display the
 * current state to the player.
 */
void Map::draw() {
    // For a simple text-based representation, we'll print a grid
    // with '#' for boundaries, 'O' for snake body, and '*' for food
    
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
    
    // Map interior
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        
        for (int x = 0; x < width_; ++x) {
            // For now, just print empty space
            // In a full implementation, this would check snake and food positions
            std::cout << " ";
        }
        
        std::cout << "#\n";  // Right border
    }
    
    // Bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the game map in grid cells.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the game map in grid cells.
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x coordinate to check
 * @param y The y coordinate to check
 * @return true if the position is within the map boundaries, false otherwise
 */
bool Map::is_within_bounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}