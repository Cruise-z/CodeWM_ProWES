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
 * @param width The width of the map in grid units
 * @param height The height of the map in grid units
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method is responsible for rendering the map, including any
 * obstacles or boundaries. It's typically called during the game loop
 * to update the display.
 */
void Map::draw() const {
    // Simple ASCII representation of the map
    // In a real implementation, this might use a graphics library
    std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
    
    // Draw top boundary
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
    
    // Draw middle section
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";
        }
        std::cout << "|" << std::endl;
    }
    
    // Draw bottom boundary
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map in grid units
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map in grid units
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position A pair representing the x and y coordinates to check
 * @return true if the position is within the map boundaries, false otherwise
 */
bool Map::isInBounds(const std::pair<int, int>& position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}