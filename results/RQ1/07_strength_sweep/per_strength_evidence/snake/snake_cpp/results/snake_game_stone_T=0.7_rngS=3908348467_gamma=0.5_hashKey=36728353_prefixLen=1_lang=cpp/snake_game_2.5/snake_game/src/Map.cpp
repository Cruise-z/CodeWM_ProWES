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
 * the standard output stream.
 * 
 * @param snake The snake object to render.
 * @param food The food object to render.
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
void Map::draw(const class Snake& snake, const class Food& food, int map_width, int map_height) const {
  // Create a 2D grid representation of the map
  std::vector<std::vector<char>> grid(map_height, std::vector<char>(map_width, ' '));
  
  // Draw map boundaries
  for (int x = 0; x < map_width; ++x) {
    grid[0][x] = '-';
    grid[map_height - 1][x] = '-';
  }
  for (int y = 0; y < map_height; ++y) {
    grid[y][0] = '|';
    grid[y][map_width - 1] = '|';
  }
  
  // Draw snake body
  for (size_t i = 0; i < snake.get_length(); ++i) {
    Position pos = snake.get_head_position();
    if (i > 0) {  // Skip head for body drawing
      // For simplicity, we'll just draw the head differently
      grid[pos.y][pos.x] = 'O';  // Snake head
    } else {
      grid[pos.y][pos.x] = 'o';  // Snake body segment
    }
  }
  
  // Draw food if active
  if (food.is_active()) {
    Position food_pos = food.get_position();
    grid[food_pos.y][food_pos.x] = 'X';
  }
  
  // Print the grid
  for (int y = 0; y < map_height; ++y) {
    for (int x = 0; x < map_width; ++x) {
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