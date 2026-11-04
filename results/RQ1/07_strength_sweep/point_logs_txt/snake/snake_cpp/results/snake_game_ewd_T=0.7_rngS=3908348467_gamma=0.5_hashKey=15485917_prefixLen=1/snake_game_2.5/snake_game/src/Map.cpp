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
 * @param width The width of the map
 * @param height The height of the map
 */
Map::Map(int width, int height)
    : width_(width), height_(height) {
    // Validate dimensions
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive integers");
    }
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method could be used to render the map to the console or a graphical interface.
 * For now, it's a placeholder that can be extended for visualization purposes.
 */
void Map::draw() const {
    // In a real implementation, this would draw the map
    // For this example, we'll just print a simple representation
    std::cout << "Map dimensions: " << width_ << " x " << height_ << std::endl;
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

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return true if the position is within bounds, false otherwise
 */
bool Map::isInBounds(const std::pair<int, int>& position) const {
    return position.first >= 0 && position.first < width_ &&
           position.second >= 0 && position.second < height_;
}