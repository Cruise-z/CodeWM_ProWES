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
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width Width of the map in cells
 * @param height Height of the map in cells
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position A pair representing the x and y coordinates to check
 * @return true if the position is within the map, false otherwise
 */
bool Map::isInBounds(const std::pair<int, int>& position) const {
    const auto& [x, y] = position;
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map in cells
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map in cells
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method could be used to render the map visually, though in a
 * headless environment it might just log information or perform other
 * operations.
 */
void Map::draw() const {
    // In a headless environment, we might just log the map dimensions
    // or perform other operations
    std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}