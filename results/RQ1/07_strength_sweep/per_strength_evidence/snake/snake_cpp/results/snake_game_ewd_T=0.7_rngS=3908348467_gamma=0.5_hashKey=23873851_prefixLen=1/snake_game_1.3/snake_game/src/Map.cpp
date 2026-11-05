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
 * @brief Construct a new Map object with specified dimensions.
 * 
 * Initializes the game map with given width and height.
 * 
 * @param width The width of the game map in grid cells.
 * @param height The height of the game map in grid cells.
 */
Map::Map(int width, int height) : width_(width), height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

/**
 * @brief Draw the current state of the game map.
 * 
 * This method renders the game map, including boundaries and any game elements.
 * In a terminal-based implementation, this might print ASCII characters.
 */
void Map::draw() const {
    // Create a simple grid representation
    std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
    
    // Draw boundaries
    for (int i = 0; i < width_; ++i) {
        grid[0][i] = '#';           // Top boundary
        grid[height_ - 1][i] = '#'; // Bottom boundary
    }
    for (int i = 0; i < height_; ++i) {
        grid[i][0] = '#';           // Left boundary
        grid[i][width_ - 1] = '#';  // Right boundary
    }
    
    // Print the grid
    for (int i = 0; i < height_; ++i) {
        for (int j = 0; j < width_; ++j) {
            std::cout << grid[i][j];
        }
        std::cout << '\n';
    }
}

/**
 * @brief Get the width of the game map.
 * 
 * @return int The width of the map in grid cells.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Get the height of the game map.
 * 
 * @return int The height of the map in grid cells.
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Check if a given point is within the map boundaries.
 * 
 * @param point The point to check.
 * @return true if the point is within the map boundaries, false otherwise.
 */
bool Map::is_within_bounds(const Point& point) const {
    return (point.first >= 0 && point.first < width_ && 
            point.second >= 0 && point.second < height_);
}

/**
 * @brief Check if a given point is at a boundary edge.
 * 
 * @param point The point to check.
 * @return true if the point is on the edge of the map, false otherwise.
 */
bool Map::is_on_edge(const Point& point) const {
    return (point.first == 0 || point.first == width_ - 1 ||
            point.second == 0 || point.second == height_ - 1);
}