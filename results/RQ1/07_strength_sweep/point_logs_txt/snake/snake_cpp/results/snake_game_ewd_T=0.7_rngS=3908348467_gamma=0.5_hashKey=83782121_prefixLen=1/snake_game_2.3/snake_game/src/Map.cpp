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
 * Creates a map with standard dimensions (20x20) suitable for
 * a basic snake game implementation.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Constructs a new Map instance with custom dimensions.
 * 
 * Creates a map with specified width and height.
 * 
 * @param width Width of the map in cells
 * @param height Height of the map in cells
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the map to the display, showing boundaries and any
 * game elements like the snake and food.
 */
void Map::draw() const {
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
    
    // Draw middle section
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space
        }
        std::cout << "#\n";  // Right border
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Determines whether a coordinate pair falls within the valid
 * playing area of the map.
 * 
 * @param position The position to check
 * @return true if position is within map boundaries
 * @return false if position is outside map boundaries
 */
bool Map::is_within_bounds(const Position& position) const {
    return (position.first >= 0 && position.first < height_ &&
            position.second >= 0 && position.second < width_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int Width in cells
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int Height in cells
 */
int Map::get_height() const {
    return height_;
}