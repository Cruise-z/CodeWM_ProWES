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
 * Initializes the map with default dimensions.
 */
Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {
}

/**
 * @brief Draws the current game state to the console.
 * 
 * This method renders the map boundaries, snake, and food to
 * provide a visual representation of the game state.
 * 
 * @param snake The snake entity to render.
 * @param food The food item to render.
 */
void Map::draw(const class Snake& snake, const class Food& food) const {
  // Create a 2D grid to represent the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw the snake
  auto snake_body = snake.get_body();
  for (size_t i = 0; i < snake_body.size(); ++i) {
    const Position& pos = snake_body[i];
    if (pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_) {
      // Head is represented by 'O', body by 'o'
      grid[pos.y][pos.x] = (i == 0) ? 'O' : 'o';
    }
  }
  
  // Draw the food
  if (food.is_active()) {
    Position food_pos = food.get_position();
    if (food_pos.x >= 0 && food_pos.x < width_ && 
        food_pos.y >= 0 && food_pos.y < height_) {
      grid[food_pos.y][food_pos.x] = '*';
    }
  }
  
  // Draw the borders
  for (int x = 0; x < width_; ++x) {
    grid[0][x] = '-';
    grid[height_ - 1][x] = '-';
  }
  for (int y = 0; y < height_; ++y) {
    grid[y][0] = '|';
    grid[y][width_ - 1] = '|';
  }
  
  // Draw the grid
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << '\n';
  }
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the map in grid cells.
 */
int Map::get_width() const {
  return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the map in grid cells.
 */
int Map::get_height() const {
  return height_;
}