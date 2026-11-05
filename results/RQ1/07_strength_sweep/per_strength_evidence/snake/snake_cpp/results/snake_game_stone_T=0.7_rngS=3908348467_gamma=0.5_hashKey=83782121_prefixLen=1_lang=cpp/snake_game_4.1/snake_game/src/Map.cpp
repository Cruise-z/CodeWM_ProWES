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

/**
 * @brief Construct a new Map object
 * 
 * @param width the width of the map
 * @param height the height of the map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Destroy the Map object
 */
Map::~Map() = default;

/**
 * @brief Draw the game map
 * 
 * This method handles the rendering of the game map.
 * Implementation may vary depending on the display system.
 */
void Map::draw() const {
    // Placeholder implementation for drawing the map
    // In a real implementation, this might render to console or graphics
    for (int i = 0; i < height_; ++i) {
        for (int j = 0; j < width_; ++j) {
            // Draw map boundary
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
 * @brief Get the width of the map
 * 
 * @return int the width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map
 * 
 * @return int the height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Check if a position is within map boundaries
 * 
 * @param x the x coordinate to check
 * @param y the y coordinate to check
 * @return true if position is within bounds
 * @return false if position is outside bounds
 */
bool Map::isInBounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}