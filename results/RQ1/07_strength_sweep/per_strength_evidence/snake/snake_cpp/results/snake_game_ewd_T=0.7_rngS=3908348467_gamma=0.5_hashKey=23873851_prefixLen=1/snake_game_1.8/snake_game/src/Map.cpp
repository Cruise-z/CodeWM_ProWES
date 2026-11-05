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
#include <stdexcept>

/**
 * @brief Construct a new Map object with default size
 * 
 * Creates a map with default dimensions of 20x20 cells.
 */
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Construct a new Map object with specified dimensions
 * 
 * Creates a map with the specified width and height in cells.
 * 
 * @param width The width of the map in cells
 * @param height The height of the map in cells
 */
Map::Map(int width, int height) : width_(width), height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

/**
 * @brief Get the dimensions of the map
 * 
 * @return std::pair<int, int> The width and height of the map
 */
std::pair<int, int> Map::get_size() const {
    return {width_, height_};
}

/**
 * @brief Check if a position is within the map boundaries
 * 
 * @param position The position to check
 * @return true if the position is within the map boundaries
 * @return false if the position is outside the map boundaries
 */
bool Map::is_within_bounds(const std::pair<int, int>& position) const {
    int row = position.first;
    int col = position.second;
    
    return (row >= 0 && row < height_ && col >= 0 && col < width_);
}

/**
 * @brief Check if a position is valid (within map boundaries and not occupied)
 * 
 * @param position The position to check
 * @return true if the position is valid
 * @return false if the position is invalid
 */
bool Map::is_valid_position(const std::pair<int, int>& position) const {
    // For now, we only check if the position is within bounds
    // In a more complete implementation, this might check if the position
    // is occupied by another object (like the snake)
    return is_within_bounds(position);
}