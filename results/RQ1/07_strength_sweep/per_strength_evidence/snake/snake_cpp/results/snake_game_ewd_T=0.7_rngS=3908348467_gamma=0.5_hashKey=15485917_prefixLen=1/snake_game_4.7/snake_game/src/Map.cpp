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
Map::Map(std::uint32_t width, std::uint32_t height)
    : width_(width), height_(height) {}

/**
 * @brief Draws the current game map.
 * 
 * This method is responsible for rendering the map, including boundaries
 * and any game elements that need visual representation.
 */
void Map::draw() const {
    // Draw top border
    std::cout << "+";
    for (std::uint32_t i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
    
    // Draw middle rows
    for (std::uint32_t y = 0; y < height_; ++y) {
        std::cout << "|";
        for (std::uint32_t x = 0; x < width_; ++x) {
            std::cout << " ";
        }
        std::cout << "|" << std::endl;
    }
    
    // Draw bottom border
    std::cout << "+";
    for (std::uint32_t i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point Point to check
 * @return true if point is within map boundaries, false otherwise
 */
bool Map::isInBounds(const Point& point) const {
    return (point.x >= 0 && point.x < static_cast<std::int32_t>(width_) &&
            point.y >= 0 && point.y < static_cast<std::int32_t>(height_));
}

/**
 * @brief Gets the width of the map.
 * 
 * @return std::uint32_t Width in cells
 */
std::uint32_t Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return std::uint32_t Height in cells
 */
std::uint32_t Map::getHeight() const {
    return height_;
}