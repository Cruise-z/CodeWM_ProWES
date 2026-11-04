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
#include <vector>

/**
 * @brief Constructs a new Map instance.
 * 
 * Initializes the game map with specified width and height.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(std::int32_t width, std::int32_t height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method renders the game map, showing the snake, food, and boundaries.
 * In a console-based implementation, this would print the map to the terminal.
 */
void Map::draw() const {
    // Create a simple ASCII representation of the map
    // For demonstration, we'll create a grid with borders
    std::cout << "+";
    for (std::int32_t i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
    
    for (std::int32_t y = 0; y < height_; ++y) {
        std::cout << "|";
        for (std::int32_t x = 0; x < width_; ++x) {
            // For now, just print empty spaces
            // In a more complete implementation, this would show snake and food
            std::cout << " ";
        }
        std::cout << "|" << std::endl;
    }
    
    std::cout << "+";
    for (std::int32_t i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check as [x, y].
 * @return true if the position is within the map boundaries, false otherwise.
 */
bool Map::is_within_bounds(const std::vector<std::int32_t>& position) const {
    return (position[0] >= 0 && position[0] < width_ &&
            position[1] >= 0 && position[1] < height_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the game map.
 */
std::int32_t Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the game map.
 */
std::int32_t Map::get_height() const {
    return height_;
}