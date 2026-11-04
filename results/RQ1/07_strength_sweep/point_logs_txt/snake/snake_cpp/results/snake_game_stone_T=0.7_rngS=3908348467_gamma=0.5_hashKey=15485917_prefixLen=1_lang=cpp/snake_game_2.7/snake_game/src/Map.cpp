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
 * Initializes the map with specified width and height dimensions.
 * 
 * @param width The width of the game map
 * @param height The height of the game map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method renders the map, including boundaries and any game elements
 * such as the snake and food. It's typically called during the game loop
 * to update the display.
 */
void Map::draw() const {
    // Create a simple grid representation
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Print border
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
 * @brief Gets the width of the game map.
 * 
 * @return The width of the map
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the map
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check as a pair (x, y)
 * @return true if the position is within bounds, false otherwise
 */
bool Map::is_within_bounds(std::pair<int, int> position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}