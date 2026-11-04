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
 * @param width Width of the map in cells
 * @param height Height of the map in cells
 */
Map::Map(uint16_t width, uint16_t height)
    : width_(width),
      height_(height) {}

/**
 * @brief Gets the width of the map.
 * 
 * @return Width of the map
 */
uint16_t Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return Height of the map
 */
uint16_t Map::GetHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is valid (within map boundaries).
 * 
 * @param position Position to check
 * @return True if position is within map boundaries, false otherwise
 */
bool Map::IsValidPosition(const Position& position) const {
    return (position.x >= 0 && position.x < static_cast<int16_t>(width_) &&
            position.y >= 0 && position.y < static_cast<int16_t>(height_));
}