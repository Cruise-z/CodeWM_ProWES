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
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the game map
 * @param height The height of the game map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method is responsible for rendering the map, including
 * boundaries and any game elements like the snake and food.
 * In a terminal-based implementation, this might print characters
 * to represent different elements.
 */
void Map::draw() const {
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw middle part of the map
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space inside the map
        }
        
        std::cout << "#";  // Right border
        std::cout << std::endl;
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
 * @return int The width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x-coordinate to check
 * @param y The y-coordinate to check
 * @return bool True if the position is within the map, false otherwise
 */
bool Map::isInBounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}