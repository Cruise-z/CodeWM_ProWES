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
 * Initializes the game map with predefined dimensions.
 */
Map::Map()
    : width_(MapDimensions::WIDTH),
      height_(MapDimensions::HEIGHT) {
}

/**
 * @brief Draws the current game state on the map.
 * 
 * This method renders the snake, food, and map boundaries
 * to visualize the current game state.
 * 
 * @param snake Reference to the snake to render.
 * @param food Reference to the food to render.
 */
void Map::draw(const Snake& snake, const Food& food) const {
    // Create a grid representation of the map
    std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
    
    // Draw the snake
    const auto snake_body = snake.getBody();
    for (size_t i = 0; i < snake_body.size(); ++i) {
        const Point& segment = snake_body[i];
        if (i == 0) {
            // Head of the snake
            grid[segment.y][segment.x] = 'H';
        } else {
            // Body of the snake
            grid[segment.y][segment.x] = 'o';
        }
    }
    
    // Draw the food
    const Point food_pos = food.getPosition();
    grid[food_pos.y][food_pos.x] = '*';
    
    // Draw the boundaries
    for (uint16_t x = 0; x < width_; ++x) {
        grid[0][x] = '-';
        grid[height_ - 1][x] = '-';
    }
    for (uint16_t y = 0; y < height_; ++y) {
        grid[y][0] = '|';
        grid[y][width_ - 1] = '|';
    }
    
    // Print the grid
    for (uint16_t y = 0; y < height_; ++y) {
        for (uint16_t x = 0; x < width_; ++x) {
            std::cout << grid[y][x];
        }
        std::cout << std::endl;
    }
    std::cout << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position Point to check for boundary inclusion.
 * @return true if the position is within the map, false otherwise.
 */
bool Map::isInBounds(const Point& position) const {
    return (position.x >= 0 && position.x < static_cast<int16_t>(width_) &&
            position.y >= 0 && position.y < static_cast<int16_t>(height_));
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return uint16_t representing the map width.
 */
uint16_t Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return uint16_t representing the map height.
 */
uint16_t Map::getHeight() const {
    return height_;
}