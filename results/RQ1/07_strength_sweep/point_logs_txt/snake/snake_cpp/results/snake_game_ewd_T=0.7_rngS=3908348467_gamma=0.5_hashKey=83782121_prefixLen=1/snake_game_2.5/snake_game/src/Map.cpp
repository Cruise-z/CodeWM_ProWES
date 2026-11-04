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
 * Initializes the map with default dimensions. The map serves
 * as the playing field for the snake and food entities.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Draws the game map.
 * 
 * Renders the visual representation of the map. In a terminal-based
 * implementation, this might print the map to stdout with borders
 * and markers for snake and food positions.
 */
void Map::draw() const {
    // Create a simple ASCII representation of the map
    std::cout << "+" << std::string(width_, '-') << "+" << std::endl;
    
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";
        for (int x = 0; x < width_; ++x) {
            // For a basic visualization, we could add snake and food here
            // But for now, just print empty space
            std::cout << " ";
        }
        std::cout << "|" << std::endl;
    }
    
    std::cout << "+" << std::string(width_, '-') << "+" << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Determines whether a specified coordinate pair falls within
 * the valid playable area of the map.
 * 
 * @param position The x,y coordinates to check.
 * @return true if the position is within bounds, false otherwise.
 */
bool Map::is_within_bounds(const std::pair<int, int>& position) const {
    const auto& [x, y] = position;
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the game map in cells.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the game map in cells.
 */
int Map::get_height() const {
    return height_;
}