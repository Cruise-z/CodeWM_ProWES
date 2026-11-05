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
#include <vector>

/**
 * @brief Construct a new Map object.
 *
 * @param width Width of the map
 * @param height Height of the map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Ensure minimum map size
    if (width_ < 1) width_ = 1;
    if (height_ < 1) height_ = 1;
}

/**
 * @brief Get the width of the map.
 *
 * @return Width of the map
 */
int Map::GetWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map.
 *
 * @return Height of the map
 */
int Map::GetHeight() const {
    return height_;
}

/**
 * @brief Draw the current state of the map.
 *
 * This method prints the map to the console, showing the snake and food.
 */
void Map::Draw() const {
    // Create a 2D grid representation of the map
    std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, '.'));
    
    // Draw snake (using 'S' for snake head, 's' for body segments)
    // Note: We assume the Snake class provides its positions
    // This is a simplified drawing where we would normally have access to 
    // snake positions through some mechanism
    
    // Draw food (using 'F')
    // This is a simplified drawing where we would normally have access to 
    // food position through some mechanism
    
    // Print the grid row by row
    for (int i = 0; i < height_; ++i) {
        for (int j = 0; j < width_; ++j) {
            std::cout << grid[i][j];
        }
        std::cout << '\n';
    }
}