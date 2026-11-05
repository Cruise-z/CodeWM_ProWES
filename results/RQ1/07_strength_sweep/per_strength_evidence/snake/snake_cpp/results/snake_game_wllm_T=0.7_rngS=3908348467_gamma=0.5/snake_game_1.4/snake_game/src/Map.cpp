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
 * @brief Construct a new Map object.
 * 
 * Initializes the map with default dimensions.
 */
Map::Map()
    : width_(kMapWidth),
      height_(kMapHeight) {
}

/**
 * @brief Check if a position is within the map boundaries.
 * 
 * @param position The position to check
 * @return true if the position is within the map boundaries, false otherwise
 */
bool Map::IsValidPosition(const Position& position) const {
    return (position.x >= 0 && position.x < width_ &&
            position.y >= 0 && position.y < height_);
}

/**
 * @brief Check if a position collides with the map boundaries.
 * 
 * @param position The position to check
 * @return true if the position is outside the map boundaries, false otherwise
 */
bool Map::IsOutOfBounds(const Position& position) const {
    return !IsValidPosition(position);
}

/**
 * @brief Draw the current state of the map.
 * 
 * Renders the map with the snake and food in their current positions.
 * This is a placeholder for actual rendering logic.
 */
void Map::Draw() const {
    // Create a simple grid representation
    for (int32_t y = 0; y < height_; ++y) {
        for (int32_t x = 0; x < width_; ++x) {
            // Print border
            if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << std::endl;
    }
}

/**
 * @brief Get the width of the map.
 * 
 * @return int32_t The width of the map
 */
int32_t Map::GetWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map.
 * 
 * @return int32_t The height of the map
 */
int32_t Map::GetHeight() const {
    return height_;
}