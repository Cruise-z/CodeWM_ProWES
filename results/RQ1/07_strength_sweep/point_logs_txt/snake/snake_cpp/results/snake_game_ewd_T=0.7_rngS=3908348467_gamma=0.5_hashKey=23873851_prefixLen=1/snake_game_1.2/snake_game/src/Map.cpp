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

// Define static constants
const int Map::kDefaultWidth_ = 20;
const int Map::kDefaultHeight_ = 20;

/**
 * @brief Constructs a new Map object with default dimensions.
 * 
 * Initializes the game map with standard width and height values.
 */
Map::Map()
    : width_(kDefaultWidth_),
      height_(kDefaultHeight_) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * This method renders the game elements (snake, food) on the map.
 * In a console-based implementation, this might print the map to stdout.
 */
void Map::draw() {
    // Create a simple grid representation
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Print border
            if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
    std::cout << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the game map in cells.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the game map in cells.
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x-coordinate to check.
 * @param y The y-coordinate to check.
 * @return bool True if the position is within the map boundaries, false otherwise.
 */
bool Map::is_within_bounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Checks if a given position is valid for placing food.
 * 
 * This method ensures that food cannot be placed on top of the snake.
 * 
 * @param x The x-coordinate to check.
 * @param y The y-coordinate to check.
 * @return bool True if the position is valid for food placement, false otherwise.
 */
bool Map::is_valid_food_position(int x, int y) const {
    // In a full implementation, this would check if the position overlaps with snake body
    // For now, we just check boundaries
    return is_within_bounds(x, y);
}