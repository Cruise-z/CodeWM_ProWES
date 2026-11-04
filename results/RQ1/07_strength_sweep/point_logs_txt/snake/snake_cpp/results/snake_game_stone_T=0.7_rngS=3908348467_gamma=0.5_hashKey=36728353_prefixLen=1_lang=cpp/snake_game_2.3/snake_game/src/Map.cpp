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
 * @brief Constructs a new Map instance.
 * 
 * Initializes the map with specified width and height dimensions.
 * 
 * @param width The width of the map (default: 20)
 * @param height The height of the map (default: 20)
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize the grid with empty spaces
    grid_.resize(height_, std::vector<char>(width_, ' '));
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method outputs the map representation to the console, showing
 * the boundaries and any game elements (snake, food) present.
 */
void Map::draw() const {
    // Clear the console (platform dependent)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw top border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
    
    // Draw map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";
        for (int x = 0; x < width_; ++x) {
            std::cout << grid_[y][x];
        }
        std::cout << "|" << std::endl;
    }
    
    // Draw bottom border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return true if the position is inside the map, false otherwise
 */
bool Map::is_inside(const Position& position) const {
    return position.x >= 0 && position.x < width_ && 
           position.y >= 0 && position.y < height_;
}