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
    // Validate dimensions
    if (width <= 0 || height <= 0) {
        // In a real implementation, we might throw an exception or set default values
        // For this exercise, we'll assume valid inputs
    }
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

    // For now, we'll just print the basic grid structure
    // In a more complete implementation, this would include rendering snake and food
    
    // Print top border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
    
    // Print each row
    for (int i = 0; i < height_; ++i) {
        std::cout << "|";
        for (int j = 0; j < width_; ++j) {
            std::cout << grid[i][j];
        }
        std::cout << "|" << std::endl;
    }
    
    // Print bottom border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
}