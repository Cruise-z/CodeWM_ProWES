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
 * @param width The width of the game map
 * @param height The height of the game map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method is responsible for rendering the game map, including
 * the snake, food, and boundaries. It's typically called during each
 * iteration of the game loop.
 */
void Map::draw() const {
    // Create a 2D grid representation of the map
    // Initialize with empty spaces
    for (int i = 0; i < height_; ++i) {
        for (int j = 0; j < width_; ++j) {
            // Print boundary walls
            if (i == 0 || i == height_ - 1 || j == 0 || j == width_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << std::endl;
    }
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return true if the position is within the map boundaries
 * @return false otherwise
 */
bool Map::is_within_boundaries(const std::pair<int, int>& position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the map
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the map
 */
int Map::get_height() const {
    return height_;
}