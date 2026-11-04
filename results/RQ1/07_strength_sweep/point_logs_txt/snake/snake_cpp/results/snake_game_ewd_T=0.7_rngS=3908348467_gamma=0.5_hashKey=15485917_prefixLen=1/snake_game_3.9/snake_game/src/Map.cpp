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
#include <string>

/**
 * @brief Constructs a new Map instance with specified dimensions
 * @param width Width of the game map
 * @param height Height of the game map
 */
Map::Map(std::int32_t width, std::int32_t height)
    : width_(width), height_(height) {
    // Validate dimensions
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

/**
 * @brief Draws the game map
 * 
 * This method is responsible for rendering the game map to the display.
 * In a terminal-based implementation, this might print borders and
 * mark positions of game elements.
 */
void Map::draw() const {
    // Create a simple border representation
    std::string border(width_ + 2, '*');
    
    // Print top border
    std::cout << border << std::endl;
    
    // Print each row of the map
    for (std::int32_t y = 0; y < height_; ++y) {
        std::cout << "*";  // Left border
        
        // Fill the row with empty spaces
        for (std::int32_t x = 0; x < width_; ++x) {
            std::cout << " ";
        }
        
        std::cout << "*" << std::endl;  // Right border
    }
    
    // Print bottom border
    std::cout << border << std::endl;
}

/**
 * @brief Gets the width of the game map
 * @return Width of the map
 */
std::int32_t Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map
 * @return Height of the map
 */
std::int32_t Map::getHeight() const {
    return height_;
}