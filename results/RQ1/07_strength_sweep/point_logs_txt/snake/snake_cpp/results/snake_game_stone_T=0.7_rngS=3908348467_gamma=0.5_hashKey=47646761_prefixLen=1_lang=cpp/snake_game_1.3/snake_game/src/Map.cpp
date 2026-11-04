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
 * @param width Width of the map in cells.
 * @param height Height of the map in cells.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize the grid with empty spaces
    grid_.resize(height_);
    for (int i = 0; i < height_; ++i) {
        grid_[i].resize(width_, '.');
    }
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method outputs the map to standard output, showing the snake,
 * food, and empty spaces.
 */
void Map::draw() const {
    // Print top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Print map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << grid_[y][x];
        }
        std::cout << "#";  // Right border
        std::cout << std::endl;
    }
    
    // Print bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return Width of the map in cells.
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return Height of the map in cells.
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check.
 * @return True if position is within map boundaries, false otherwise.
 */
bool Map::isInBounds(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}