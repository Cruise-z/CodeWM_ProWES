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
 * @param width Width of the map in cells
 * @param height Height of the map in cells
 */
Map::Map(std::uint32_t width, std::uint32_t height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Gets the width of the map.
 * 
 * @return Width of the map in cells
 */
std::uint32_t Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return Height of the map in cells
 */
std::uint32_t Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point Point to check
 * @return True if point is within map boundaries, false otherwise
 */
bool Map::is_within_bounds(const Point& point) const {
    return (point.x >= 0 && point.x < static_cast<int32_t>(width_) &&
            point.y >= 0 && point.y < static_cast<int32_t>(height_));
}

/**
 * @brief Draws the map (placeholder for future UI implementation).
 * 
 * This method is intended to be overridden or extended for actual
 * rendering purposes in a graphical environment.
 */
void Map::draw() const {
    // Placeholder implementation - in a real game this would render the map
    std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}