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
 * Initializes the map with specified width and height dimensions.
 * 
 * @param width The width of the game map
 * @param height The height of the game map
 */
Map::Map(int width, int height) 
    : width_(width), 
      height_(height) {
    // Validate dimensions
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive integers");
    }
}

/**
 * @brief Draws the game map.
 * 
 * This method is responsible for rendering the game map to the display.
 * In a console-based implementation, this might print the map to stdout.
 * In a graphical implementation, this would handle rendering logic.
 */
void Map::draw() const {
    // Simple ASCII representation of the map
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space for now
        }
        std::cout << "#";  // Right border
        std::cout << std::endl;
    }
    
    // Bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the map in cells
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the map in cells
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return true if the position is inside the map, false otherwise
 */
bool Map::is_valid_position(std::pair<int, int> position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}