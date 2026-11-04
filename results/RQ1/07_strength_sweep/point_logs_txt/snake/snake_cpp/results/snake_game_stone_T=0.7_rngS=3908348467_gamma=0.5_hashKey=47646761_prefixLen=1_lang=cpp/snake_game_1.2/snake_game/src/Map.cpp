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
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(std::int32_t width, std::int32_t height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the map with the snake and food positioned accordingly.
 * 
 * @param snake_body The current body positions of the snake.
 * @param food_position The current position of the food.
 */
void Map::draw(const std::vector<std::vector<std::int32_t>>& snake_body,
               const std::vector<std::int32_t>& food_position) const {
    // Create a grid representation of the map
    std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
    
    // Place food on the grid
    if (!food_position.empty()) {
        grid[food_position[1]][food_position[0]] = 'F';
    }
    
    // Place snake on the grid
    for (size_t i = 0; i < snake_body.size(); ++i) {
        const auto& segment = snake_body[i];
        if (!segment.empty()) {
            // Head is marked with 'H', body with 'S'
            char symbol = (i == 0) ? 'H' : 'S';
            grid[segment[1]][segment[0]] = symbol;
        }
    }
    
    // Draw the grid with borders
    std::cout << "+" << std::string(width_, '-') << "+" << std::endl;
    for (std::int32_t y = 0; y < height_; ++y) {
        std::cout << "|";
        for (std::int32_t x = 0; x < width_; ++x) {
            std::cout << grid[y][x];
        }
        std::cout << "|" << std::endl;
    }
    std::cout << "+" << std::string(width_, '-') << "+" << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the map.
 */
std::int32_t Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the map.
 */
std::int32_t Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check as a vector [x, y].
 * @return true if the position is within the map, false otherwise.
 */
bool Map::is_within_bounds(const std::vector<std::int32_t>& position) const {
    if (position.empty()) {
        return false;
    }
    
    std::int32_t x = position[0];
    std::int32_t y = position[1];
    
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}