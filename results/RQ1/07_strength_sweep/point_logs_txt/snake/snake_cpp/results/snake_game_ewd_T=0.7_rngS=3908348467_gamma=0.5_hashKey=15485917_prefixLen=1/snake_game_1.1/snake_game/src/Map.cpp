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
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Initializes the map with a standard 20x20 grid.
 */
Map::Map() : Map(20, 20) {}

/**
 * @brief Constructs a new Map instance with custom dimensions.
 * 
 * @param width The width of the game map
 * @param height The height of the game map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return true if the position is valid, false otherwise
 */
bool Map::is_valid_position(const Position& position) const {
    return (position.x >= 0 && position.x < width_ &&
            position.y >= 0 && position.y < height_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the map
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the map
 */
int Map::get_height() const {
    return height_;
}