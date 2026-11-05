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

/**
 * @brief Constructs a new Map instance.
 * 
 * @param width Width of the game map
 * @param height Height of the game map
 */
Map::Map(uint16_t width, uint16_t height)
    : width_(width),
      height_(height) {
    // Validate map dimensions
    if (width_ == 0 || height_ == 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

/**
 * @brief Draws the game map.
 * 
 * This method is responsible for rendering the game map,
 * including boundaries and any other visual elements.
 * In a headless environment, this could be a no-op or
 * provide information for visualization.
 */
void Map::Draw() const {
    // In a headless environment, this could be a no-op
    // Or it could log information for visualization
    // For now, we'll leave it empty as a placeholder
}

/**
 * @brief Checks if a given point is out of map boundaries.
 * 
 * @param point Point to check for collision
 * @return true if collision (out of bounds), false otherwise
 */
bool Map::IsCollision(const Point& point) const {
    return (point.x < 0 || point.x >= static_cast<int16_t>(width_) ||
            point.y < 0 || point.y >= static_cast<int16_t>(height_));
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return Width of the map
 */
uint16_t Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return Height of the map
 */
uint16_t Map::GetHeight() const {
    return height_;
}