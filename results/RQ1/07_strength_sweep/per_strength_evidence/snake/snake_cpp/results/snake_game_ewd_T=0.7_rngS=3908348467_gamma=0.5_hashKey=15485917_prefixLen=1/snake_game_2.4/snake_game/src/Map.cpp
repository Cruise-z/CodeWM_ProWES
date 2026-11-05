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
 * Initializes the map with specified width and height.
 * 
 * @param width The width of the map.
 * @param height The height of the map.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method is responsible for rendering the map, including
 * displaying the snake, food, and boundaries.
 * 
 * Note: In a headless environment, this might be a no-op or
 * provide alternative visualization.
 */
void Map::draw() const {
    // Create a simple ASCII representation of the map
    // In a real implementation, this could be more sophisticated
    
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "#"; // Left border
        
        for (int x = 0; x < width_; ++x) {
            // For now, just print empty spaces
            // In a full implementation, we would check for snake and food positions here
            std::cout << " ";
        }
        
        std::cout << "#"; // Right border
        std::cout << std::endl;
    }
    
    // Bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check.
 * @return True if the position is within the map, false otherwise.
 */
bool Map::is_within_bounds(const std::pair<int, int>& position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map.
 */
int Map::get_height() const {
    return height_;
}