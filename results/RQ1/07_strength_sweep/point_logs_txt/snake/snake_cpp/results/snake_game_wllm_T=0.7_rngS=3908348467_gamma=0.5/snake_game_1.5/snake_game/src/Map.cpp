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
 * @brief Construct a new Map object.
 * 
 * Initializes the map with specified width and height.
 * 
 * @param width The width of the map.
 * @param height The height of the map.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {}

/**
 * @brief Check if a given position is inside the map boundaries.
 * 
 * @param position The position to check.
 * @return true If the position is within the map boundaries.
 * @return false If the position is outside the map boundaries.
 */
bool Map::IsInside(const std::vector<int>& position) const {
    if (position.size() < 2) {
        return false;
    }
    
    int x = position[0];
    int y = position[1];
    
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Get the width of the map.
 * 
 * @return int The width of the map.
 */
int Map::GetWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map.
 * 
 * @return int The height of the map.
 */
int Map::GetHeight() const {
    return height_;
}