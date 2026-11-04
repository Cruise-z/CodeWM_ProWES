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
 * Initializes the map with standard width and height values.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method renders the map to the display/output. In a terminal-based
 * implementation, this might print characters representing the map elements.
 */
void Map::draw() const {
    // Create a simple visual representation of the map
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Map content with left and right borders
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space for now
        }
        std::cout << "#" << std::endl;  // Right border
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
 * @return int representing the map width in cells
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int representing the map height in cells
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point The point to check
 * @return true if the point is inside the map, false otherwise
 */
bool Map::isInBounds(const Point& point) const {
    return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}