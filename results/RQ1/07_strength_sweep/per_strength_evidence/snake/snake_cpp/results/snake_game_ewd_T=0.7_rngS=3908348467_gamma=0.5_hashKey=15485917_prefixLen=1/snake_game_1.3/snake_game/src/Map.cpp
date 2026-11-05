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
 * @param width The width of the map
 * @param height The height of the map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the game map.
 * 
 * This method could be used to render the map visually, though in a
 * headless environment it might just log information or perform validation.
 */
void Map::Draw() const {
    // In a headless environment, this might just log information
    // For now, we'll just print dimensions
    std::cout << "Map dimensions: " << width_ << " x " << height_ << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map
 */
int Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map
 */
int Map::GetHeight() const {
    return height_;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point The point to check
 * @return true if the point is within the map boundaries, false otherwise
 */
bool Map::IsWithinBounds(const Point& point) const {
    return (point.x >= 0 && point.x < width_ && 
            point.y >= 0 && point.y < height_);
}