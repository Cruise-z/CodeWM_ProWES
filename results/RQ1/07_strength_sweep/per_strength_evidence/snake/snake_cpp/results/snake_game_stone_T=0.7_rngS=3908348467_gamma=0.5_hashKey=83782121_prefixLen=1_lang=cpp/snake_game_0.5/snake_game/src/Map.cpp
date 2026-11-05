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
 * Initializes the map with default dimensions.
 */
Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {
}

/**
 * @brief Draws the game map.
 * 
 * Renders the map to the display or output stream. This method
 * is responsible for visualizing the game board and its boundaries.
 */
void Map::Draw() {
    // Clear screen (platform-specific implementation)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw top border
    for (uint32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw middle section
    for (uint32_t i = 0; i < height_; ++i) {
        std::cout << "#";  // Left border
        for (uint32_t j = 0; j < width_; ++j) {
            std::cout << " ";  // Empty space
        }
        std::cout << "#" << std::endl;  // Right border
    }
    
    // Draw bottom border
    for (uint32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The x,y coordinates to check.
 * @return true if the position is within bounds, false otherwise.
 */
bool Map::IsWithinBounds(const std::vector<int>& position) const {
    if (position.size() < 2) {
        return false;
    }
    
    int x = position[0];
    int y = position[1];
    
    return (x >= 0 && x < static_cast<int>(width_) && 
            y >= 0 && y < static_cast<int>(height_));
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return uint32_t The width of the map in cells.
 */
uint32_t Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return uint32_t The height of the map in cells.
 */
uint32_t Map::GetHeight() const {
    return height_;
}