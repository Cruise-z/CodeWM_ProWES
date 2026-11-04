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
 * @param width Width of the map in cells
 * @param height Height of the map in cells
 */
Map::Map(int16_t width, int16_t height)
    : width_(width),
      height_(height) {
    // Ensure minimum dimensions
    if (width_ < 1) width_ = 1;
    if (height_ < 1) height_ = 1;
}

/**
 * @brief Gets the width of the map.
 *
 * @return Width of the map in cells
 */
int16_t Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 *
 * @return Height of the map in cells
 */
int16_t Map::GetHeight() const {
    return height_;
}

/**
 * @brief Checks if a position is within the map boundaries.
 *
 * @param position The position to check
 * @return True if the position is inside the map, false otherwise
 */
bool Map::IsInside(const Position& position) const {
    return (position.x >= 0 && position.x < width_ &&
            position.y >= 0 && position.y < height_);
}

/**
 * @brief Draws the current state of the map.
 *
 * This method is responsible for rendering the map with its contents.
 * In a real implementation, this might interact with a display system.
 */
void Map::Draw() const {
    // Simple ASCII representation for demonstration
    std::cout << "Map (" << width_ << "x" << height_ << "):" << std::endl;
    
    // Draw top border
    for (int16_t i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
    
    // Draw map content
    for (int16_t y = 0; y < height_; ++y) {
        std::cout << "|";  // Left border
        
        for (int16_t x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space for now
        }
        
        std::cout << "|" << std::endl;  // Right border
    }
    
    // Draw bottom border
    for (int16_t i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
}