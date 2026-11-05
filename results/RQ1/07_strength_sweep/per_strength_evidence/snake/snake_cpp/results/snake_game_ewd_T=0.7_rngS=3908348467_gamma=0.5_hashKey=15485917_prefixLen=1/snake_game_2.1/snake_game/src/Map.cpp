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
 * @param width The width of the game map (default: 20).
 * @param height The height of the game map (default: 20).
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method is responsible for rendering the game map, including
 * the snake, food, and boundaries. It's typically called during each
 * frame of the game loop.
 */
void Map::draw() const {
    // Create a simple grid representation for demonstration
    // In a real implementation, this might use a graphics library
    
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Map content with borders
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        
        for (int x = 0; x < width_; ++x) {
            // For now, just print empty space
            // In a complete implementation, this would show snake and food
            std::cout << " ";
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
 * @return int The width of the game map.
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the game map.
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x-coordinate to check.
 * @param y The y-coordinate to check.
 * @return bool True if the position is within bounds, false otherwise.
 */
bool Map::isInBounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}