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
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(uint32_t width, uint32_t height)
    : width_(width), height_(height) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method could be used to render the map to a display or log
 * its current state for debugging purposes.
 */
void Map::draw() const {
    std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return uint32_t The width of the map in cells.
 */
uint32_t Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return uint32_t The height of the map in cells.
 */
uint32_t Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point The point to check.
 * @return bool True if the point is inside the map, false otherwise.
 */
bool Map::is_valid_position(const Point& point) const {
    return (point.x >= 0 && point.x < static_cast<int32_t>(width_) &&
            point.y >= 0 && point.y < static_cast<int32_t>(height_));
}