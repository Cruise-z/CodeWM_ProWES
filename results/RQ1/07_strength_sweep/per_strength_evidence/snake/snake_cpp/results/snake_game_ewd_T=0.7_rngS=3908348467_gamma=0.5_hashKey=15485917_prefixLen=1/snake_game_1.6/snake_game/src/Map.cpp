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
 * @param width The width of the map (default: 20)
 * @param height The height of the map (default: 20)
 */
Map::Map(int width, int height)
    : width_(width), height_(height) {
    // Ensure dimensions are positive
    if (width_ <= 0) {
        width_ = 20;
    }
    if (height_ <= 0) {
        height_ = 20;
    }
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method could be used to render the map to a display or log
 * its current state for debugging purposes.
 */
void Map::draw() const {
    // Simple ASCII representation for debugging
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Print border
            if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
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
 * @param position A pair representing the x and y coordinates to check
 * @return true if the position is within the map, false otherwise
 */
bool Map::isValidPosition(const std::pair<int, int>& position) const {
    const auto& [x, y] = position;
    return x >= 0 && x < width_ && y >= 0 && y < height_;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map
 */
int Map::getHeight() const {
    return height_;
}