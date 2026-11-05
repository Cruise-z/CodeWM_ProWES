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
 * Initializes the map with default dimensions. The map size can be adjusted
 * by modifying the constants MAP_WIDTH and MAP_HEIGHT.
 */
Map::Map() {}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The (x, y) coordinates to check
 * @return true if the position is within the map boundaries, false otherwise
 */
bool Map::isWithinBounds(std::pair<int, int> position) const {
    return (position.first >= 0 && position.first < MAP_WIDTH &&
            position.second >= 0 && position.second < MAP_HEIGHT);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the game map
 */
int Map::getWidth() const {
    return MAP_WIDTH;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the game map
 */
int Map::getHeight() const {
    return MAP_HEIGHT;
}