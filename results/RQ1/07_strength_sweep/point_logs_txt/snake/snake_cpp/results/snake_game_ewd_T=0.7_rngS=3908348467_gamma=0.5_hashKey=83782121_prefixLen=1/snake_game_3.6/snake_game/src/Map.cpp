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
 * Creates a game map with standard width and height.
 */
Map::Map()
    : width_(DEFAULT_WIDTH),
      height_(DEFAULT_HEIGHT) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the game map in cells.
 * @param height The height of the game map in cells.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current game state on the map.
 * 
 * Renders the map with all game elements (snake, food) visible.
 * This method would typically be used for visual display.
 */
void Map::draw() const {
    // Create a simple grid representation for demonstration
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // For a simple visualization, we'll just print a border
            if (x == 0 || y == 0 || x == width_ - 1 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position A pair representing x and y coordinates to check.
 * @return True if the position is inside the map; false otherwise.
 */
bool Map::is_within_bounds(const std::pair<int, int>& position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}

/**
 * @brief Checks if a given position collides with the map boundary.
 * 
 * @param position A pair representing x and y coordinates to check.
 * @return True if the position is outside the map boundaries; false otherwise.
 */
bool Map::is_boundary_collision(const std::pair<int, int>& position) const {
    return !is_within_bounds(position);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the map in cells.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the map in cells.
 */
int Map::get_height() const {
    return height_;
}