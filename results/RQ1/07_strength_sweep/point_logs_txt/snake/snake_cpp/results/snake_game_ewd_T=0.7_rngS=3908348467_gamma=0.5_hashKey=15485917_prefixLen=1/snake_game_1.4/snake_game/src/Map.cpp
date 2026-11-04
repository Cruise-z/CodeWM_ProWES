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
 * Default values are set for width and height to ensure the map
 * always has valid dimensions.
 * 
 * @param width The width of the map (default: 20)
 * @param height The height of the map (default: 20)
 */
Map::Map(int width, int height) 
    : width_(width > 0 ? width : 20),
      height_(height > 0 ? height : 20) {
}

/**
 * @brief Gets the width of the map.
 * 
 * @return int The width of the map in cells
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return int The height of the map in cells
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method could be used to render the map visually or log its state.
 * Implementation details depend on the rendering system being used.
 */
void Map::draw() const {
    // Simple ASCII representation of the map
    // Top border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";
        }
        std::cout << "|" << std::endl;
    }
    
    // Bottom border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
}