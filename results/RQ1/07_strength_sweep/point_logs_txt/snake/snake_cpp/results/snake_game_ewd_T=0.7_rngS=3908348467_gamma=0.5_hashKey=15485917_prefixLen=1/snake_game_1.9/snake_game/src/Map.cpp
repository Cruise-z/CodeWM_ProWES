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
 * @param width The width of the map in cells.
 * @param height The height of the map in cells.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method could be used to render the map visually, although
 * in a headless environment it might just log the state or perform
 * other non-visual operations.
 */
void Map::draw() const {
    // In a headless environment, we might just log the map dimensions
    // In a visual implementation, this would draw the map grid
    std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The x,y coordinates to check.
 * @return bool True if the position is within the map, false otherwise.
 */
bool Map::isInBounds(const std::pair<int, int>& position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the map in cells.
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the map in cells.
 */
int Map::getHeight() const {
    return height_;
}