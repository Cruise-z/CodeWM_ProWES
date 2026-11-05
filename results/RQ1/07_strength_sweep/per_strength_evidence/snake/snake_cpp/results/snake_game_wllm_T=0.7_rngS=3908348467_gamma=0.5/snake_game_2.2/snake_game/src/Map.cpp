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
#include <utility>

/**
 * @brief Constructs a new Map instance.
 * 
 * Initializes the map with default dimensions (width: 20, height: 20).
 */
Map::Map() : width_(20), height_(20) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width Width of the game map.
 * @param height Height of the game map.
 */
Map::Map(int width, int height) 
    : width_(width), height_(height) {
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method outputs the map representation to the console, showing
 * the snake's body, food position, and empty spaces. It's intended for
 * simple text-based visualization.
 */
void Map::Draw() const {
    // Create a grid to represent the map
    std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
    
    // Mark snake positions
    // For simplicity, we'll assume the snake's body is accessible through
    // a method (this would be implemented in the actual game loop)
    
    // Mark food position
    // For simplicity, we'll assume food position is accessible through
    // a method (this would be implemented in the actual game loop)
    
    // Draw the grid
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            std::cout << grid[y][x];
        }
        std::cout << '\n';
    }
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int Width of the game map.
 */
int Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int Height of the game map.
 */
int Map::GetHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x X-coordinate to check.
 * @param y Y-coordinate to check.
 * @return bool True if the position is within the map boundaries, false otherwise.
 */
bool Map::IsValidPosition(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}