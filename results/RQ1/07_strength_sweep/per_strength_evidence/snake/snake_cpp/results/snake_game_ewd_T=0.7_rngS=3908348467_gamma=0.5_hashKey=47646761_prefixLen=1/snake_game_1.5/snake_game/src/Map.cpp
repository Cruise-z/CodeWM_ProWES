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
 * @param width Width of the map
 * @param height Height of the map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {}

/**
 * @brief Draws the game map.
 * 
 * This method would typically render the map to the display.
 * In a headless environment, it might just log or prepare data.
 */
void Map::draw() const {
    // In a real implementation, this would render the map to screen
    // For now, we'll just output a simple representation to console
    std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position Position to check
 * @return true if position is within bounds, false otherwise
 */
bool Map::isInBounds(const Position& position) const {
    return (position.x >= 0 && position.x < width_ &&
            position.y >= 0 && position.y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return Width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return Height of the map
 */
int Map::getHeight() const {
    return height_;
}