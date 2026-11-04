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
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Creates a map with standard dimensions of 20 rows and 20 columns.
 */
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Constructs a new Map instance with custom dimensions.
 * 
 * @param width Number of columns in the map
 * @param height Number of rows in the map
 */
Map::Map(size_t width, size_t height) : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method outputs the visual representation of the map
 * to the console or other output device. It shows the snake,
 * food, and empty spaces.
 */
void Map::draw() const {
    // Create a 2D vector to represent the map
    std::vector<std::vector<char>> display_map(height_, std::vector<char>(width_, ' '));
    
    // Draw the borders
    for (size_t i = 0; i < width_; ++i) {
        display_map[0][i] = '-';
        display_map[height_ - 1][i] = '-';
    }
    for (size_t i = 0; i < height_; ++i) {
        display_map[i][0] = '|';
        display_map[i][width_ - 1] = '|';
    }
    
    // Draw the snake (simplified representation)
    // In a full implementation, this would need access to snake data
    // For now, we'll just show a placeholder
    display_map[1][1] = 'S';  // Placeholder for snake head
    
    // Draw the food (simplified representation)
    // In a full implementation, this would need access to food data
    // For now, we'll just show a placeholder
    display_map[1][2] = 'F';  // Placeholder for food
    
    // Print the map
    for (size_t i = 0; i < height_; ++i) {
        for (size_t j = 0; j < width_; ++j) {
            std::cout << display_map[i][j];
        }
        std::cout << '\n';
    }
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The coordinates to check
 * @return true if position is within bounds, false otherwise
 */
bool Map::is_within_bounds(const Position& position) const {
    return (position.first >= 0 && 
            static_cast<size_t>(position.first) < width_ &&
            position.second >= 0 && 
            static_cast<size_t>(position.second) < height_);
}

/**
 * @brief Gets the dimensions of the map.
 * 
 * @return Dimensions Width and height of the map
 */
Map::Dimensions Map::get_dimensions() const {
    return {width_, height_};
}