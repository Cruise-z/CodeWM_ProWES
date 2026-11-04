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
 * @brief Constructs a new Map instance with specified dimensions
 * @param width The width of the map
 * @param height The height of the map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {}

/**
 * @brief Gets the width of the map
 * @return The width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map
 * @return The height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draws the game map
 * 
 * This method is responsible for rendering the game map to the display.
 * In a real implementation, this would typically output the map to the console
 * or render it to a graphical window.
 */
void Map::draw() const {
    // Simple ASCII representation of the map
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space for now
        }
        std::cout << "#" << std::endl;  // Right border
    }
    
    // Bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}