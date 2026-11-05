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
 * @brief Construct a new Map object with default dimensions.
 * 
 * Creates a map with default width and height of 20x20 cells.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Construct a new Map object with specified dimensions.
 * 
 * @param width The width of the map in cells.
 * @param height The height of the map in cells.
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draw the current state of the game map.
 * 
 * Renders the map with the snake and food positioned on it.
 * The map is displayed using ASCII characters:
 * - 'S' represents the snake head
 * - 's' represents snake body segments
 * - 'F' represents food
 * - '.' represents empty spaces
 * 
 * @param snake The snake to render on the map.
 * @param food The food to render on the map.
 */
void Map::Draw(const Snake& snake, const Food& food) const {
  // Create a 2D grid to represent the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, '.'));
  
  // Place the snake head
  Point snake_head = snake.GetPosition();
  if (IsWithinBounds(snake_head)) {
    grid[snake_head.y][snake_head.x] = 'S';
  }
  
  // Place the food
  Point food_pos = food.GetPosition();
  if (IsWithinBounds(food_pos) && !food.IsConsumed()) {
    grid[food_pos.y][food_pos.x] = 'F';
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
 * @brief Check if a given point is within the map boundaries.
 * 
 * @param point The point to check.
 * @return true if the point is within the map boundaries, false otherwise.
 */
bool Map::IsWithinBounds(const Point& point) const {
  return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}

/**
 * @brief Get the width of the map.
 * 
 * @return int The width of the map in cells.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Get the height of the map.
 * 
 * @return int The height of the map in cells.
 */
int Map::GetHeight() const {
  return height_;
}