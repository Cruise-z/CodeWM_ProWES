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
#include <algorithm>

/**
 * @brief Constructs a new Map instance.
 * 
 * @param width Width of the map
 * @param height Height of the map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize the grid with empty spaces
    grid_.resize(height_);
    for (auto& row : grid_) {
        row.resize(width_, ' ');
    }
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method outputs the map to the console, showing the snake,
 * food, and boundaries.
 */
void Map::draw() const {
    // Top border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";
        for (int x = 0; x < width_; ++x) {
            std::cout << grid_[y][x];
        }
        std::cout << "|" << std::endl;
    }
    
    // Bottom border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return Width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return Height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position Position to check
 * @return True if position is valid, false otherwise
 */
bool Map::isValidPosition(const Position& position) const {
    return (position.x >= 0 && position.x < width_ &&
            position.y >= 0 && position.y < height_);
}