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
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Initializes the map with default width and height values.
 */
Map::Map() : width_(20), height_(20) {
}

/**
 * @brief Constructs a new Map instance with custom dimensions.
 * 
 * @param width Width of the map
 * @param height Height of the map
 */
Map::Map(int width, int height) : width_(width), height_(height) {
}

/**
 * @brief Draws the game map to the console.
 * 
 * This method outputs the current state of the game map to the console,
 * showing the boundaries of the playable area.
 */
void Map::draw() const {
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw middle section with empty spaces
    for (int i = 0; i < height_; ++i) {
        std::cout << "#";
        for (int j = 0; j < width_; ++j) {
            std::cout << " ";
        }
        std::cout << "#" << std::endl;
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int Width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int Height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point Point to check
 * @return true if point is within boundaries, false otherwise
 */
bool Map::isInBounds(const Point& point) const {
    return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}