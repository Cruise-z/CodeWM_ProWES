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

Map::Map(int width, int height) : width_(width), height_(height) {
  // Initialize the grid with empty spaces
  grid_.resize(height_);
  for (int i = 0; i < height_; ++i) {
    grid_[i].resize(width_, ' ');
  }
}

void Map::Draw(const Snake& snake, const Food& food) const {
  // Create a copy of the grid to draw on
  std::vector<std::vector<char>> display_grid = grid_;
  
  // Draw the snake
  const auto& snake_body = snake.GetBody();
  for (size_t i = 0; i < snake_body.size(); ++i) {
    const Position& pos = snake_body[i];
    if (i == 0) {
      // Draw head differently
      display_grid[pos.y][pos.x] = 'O';
    } else {
      // Draw body segments
      display_grid[pos.y][pos.x] = 'o';
    }
  }
  
  // Draw the food
  if (food.IsAtPosition(food.GetPosition())) {
    Position food_pos = food.GetPosition();
    display_grid[food_pos.y][food_pos.x] = '*';
  }
  
  // Draw the borders
  for (int i = 0; i < width_; ++i) {
    display_grid[0][i] = '-';
    display_grid[height_ - 1][i] = '-';
  }
  
  for (int i = 0; i < height_; ++i) {
    display_grid[i][0] = '|';
    display_grid[i][width_ - 1] = '|';
  }
  
  // Print the grid
  for (int i = 0; i < height_; ++i) {
    for (int j = 0; j < width_; ++j) {
      std::cout << display_grid[i][j];
    }
    std::cout << std::endl;
  }
}

bool Map::IsWithinBounds(const Position& position) const {
  return (position.x >= 0 && position.x < width_ && 
          position.y >= 0 && position.y < height_);
}

bool Map::IsCollisionWithSnake(const Position& position, const Snake& snake) const {
  const auto& snake_body = snake.GetBody();
  return std::any_of(snake_body.begin(), snake_body.end(),
                     [&position](const Position& snake_pos) {
                       return snake_pos.x == position.x && snake_pos.y == position.y;
                     });
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}