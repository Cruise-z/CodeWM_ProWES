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
 * Initializes the game map with default dimensions of 20x20.
 * 
 * @param width Width of the game map (default: 20).
 * @param height Height of the game map (default: 20).
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the game map.
 * 
 * This method would typically render the map to the display.
 * In a headless environment, this might log information or
 * prepare data for visualization.
 */
void Map::Draw() const {
    // In a real implementation, this would draw the map
    // For now, we'll just print a simple representation
    std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * Returns the horizontal dimension of the game map.
 * 
 * @return int Width of the game map.
 */
int Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * Returns the vertical dimension of the game map.
 * 
 * @return int Height of the game map.
 */
int Map::GetHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Validates whether the specified coordinates fall within the valid
 * range of the game map.
 * 
 * @param x X-coordinate to check.
 * @param y Y-coordinate to check.
 * @return bool True if position is within boundaries, false otherwise.
 */
bool Map::IsValidPosition(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}