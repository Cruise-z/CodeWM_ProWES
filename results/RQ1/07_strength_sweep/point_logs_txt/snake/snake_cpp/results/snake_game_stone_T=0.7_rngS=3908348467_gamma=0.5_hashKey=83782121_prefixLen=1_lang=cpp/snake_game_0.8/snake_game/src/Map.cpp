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
 * Initializes the game map with default dimensions.
 */
Map::Map() {
}

/**
 * @brief Draws the current game state on the map.
 * 
 * This method renders the game elements (snake, food) on the map
 * according to their current positions. It provides a visual representation
 * of the game state for display purposes.
 */
void Map::Draw() {
    // Create a simple grid representation
    for (int y = 0; y < kHeight; ++y) {
        for (int x = 0; x < kWidth; ++x) {
            // Print a border around the map
            if (x == 0 || y == 0 || x == kWidth - 1 || y == kHeight - 1) {
                std::cout << "#";
            } else {
                // Empty space inside the map
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
    std::cout << "\n";
}