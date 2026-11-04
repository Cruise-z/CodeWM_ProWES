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
 * Default map size is 20x20 cells.
 */
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Constructs a new Map instance with custom dimensions.
 * 
 * @param width The width of the map in cells
 * @param height The height of the map in cells
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draws the game map boundaries.
 * 
 * This method outputs the map representation to the console or other
 * display mechanism. In a real implementation, this might render to
 * a graphical window.
 */
void Map::draw() const {
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw middle section with borders
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space inside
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
 * @return int The width of the map in cells
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the map in cells
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point The point to check
 * @return bool True if the point is within the map, false otherwise
 */
bool Map::isInBounds(const std::pair<int, int>& point) const {
    return (point.first >= 0 && point.first < width_ && 
            point.second >= 0 && point.second < height_);
}