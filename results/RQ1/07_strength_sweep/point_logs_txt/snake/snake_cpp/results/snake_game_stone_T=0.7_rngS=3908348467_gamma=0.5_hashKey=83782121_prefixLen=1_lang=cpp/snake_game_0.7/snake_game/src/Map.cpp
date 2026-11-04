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
 * Initializes the map with default dimensions (width = 20, height = 20).
 */
Map::Map() : width_(20), height_(20) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(int width, int height) : width_(width), height_(height) {
}

/**
 * @brief Draws the game map.
 * 
 * This method renders the game map to the screen or output device.
 * It should be called each frame to update the visual representation
 * of the game area.
 */
void Map::Draw() {
    // In a real implementation, this would render to screen
    // For now, we'll just print a simple representation
    std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The (x, y) coordinates to check.
 * @return bool True if the position is valid, false otherwise.
 */
bool Map::IsValidPosition(const std::pair<int, int>& position) const {
    int x = position.first;
    int y = position.second;
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the map.
 */
int Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the map.
 */
int Map::GetHeight() const {
    return height_;
}