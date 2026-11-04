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
 * 
 * @param width The width of the game map
 * @param height The height of the game map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Gets the width of the game map
 * 
 * @return Width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map
 * 
 * @return Height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draws the game map
 * 
 * This method is responsible for rendering the game map to the display.
 * In a console-based implementation, this might print the map to stdout.
 * In a graphical implementation, this would handle rendering to a window.
 */
void Map::draw() const {
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw middle part with empty space
    for (int i = 0; i < height_; ++i) {
        std::cout << "#";  // Left border
        for (int j = 0; j < width_; ++j) {
            std::cout << " ";  // Empty space
        }
        std::cout << "#";  // Right border
        std::cout << std::endl;
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}