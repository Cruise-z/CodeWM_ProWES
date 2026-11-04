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
 * Initializes the map with specified dimensions.
 *
 * @param width Width of the map in cells
 * @param height Height of the map in cells
 */
Map::Map(int16_t width, int16_t height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current game state on the map.
 *
 * Renders the map with snake, food, and borders.
 *
 * @param snake The snake to draw on the map
 * @param food The food to draw on the map
 */
void Map::Draw(const Snake& snake, const Food& food) const {
    // Create a 2D grid representation of the map
    std::vector<std::vector<char>> display_grid(height_, std::vector<char>(width_, ' '));
    
    // Draw the borders
    for (int16_t i = 0; i < width_; ++i) {
        display_grid[0][i] = '#';
        display_grid[height_ - 1][i] = '#';
    }
    for (int16_t i = 0; i < height_; ++i) {
        display_grid[i][0] = '#';
        display_grid[i][width_ - 1] = '#';
    }
    
    // Draw the snake
    const auto snake_body = snake.GetBodyPositions();
    for (size_t i = 0; i < snake_body.size(); ++i) {
        const Position& pos = snake_body[i];
        if (i == 0) {
            // Head
            display_grid[pos.y][pos.x] = 'O';
        } else {
            // Body
            display_grid[pos.y][pos.x] = 'o';
        }
    }
    
    // Draw the food
    const Position food_pos = food.GetPosition();
    display_grid[food_pos.y][food_pos.x] = '*';
    
    // Print the grid
    for (int16_t i = 0; i < height_; ++i) {
        for (int16_t j = 0; j < width_; ++j) {
            std::cout << display_grid[i][j];
        }
        std::cout << std::endl;
    }
    std::cout << std::endl;
}

/**
 * @brief Checks if a position is within the map boundaries.
 *
 * @param position The position to check
 * @return True if position is inside the map, false otherwise
 */
bool Map::IsInside(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}

/**
 * @brief Gets the width of the map.
 *
 * @return Width in cells
 */
int16_t Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 *
 * @return Height in cells
 */
int16_t Map::GetHeight() const {
    return height_;
}