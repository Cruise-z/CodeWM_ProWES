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

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
  // Ensure map dimensions are positive
  if (width_ <= 0) {
    width_ = 20;
  }
  if (height_ <= 0) {
    height_ = 20;
  }
}

void Map::Draw(const Snake& snake, const Food& food) const {
  // Create a grid to represent the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw the snake
  const auto& snake_body = snake.GetBody();
  for (size_t i = 0; i < snake_body.size(); ++i) {
    const Position& pos = snake_body[i];
    if (IsValidPosition(pos)) {
      if (i == 0) {
        // Head of the snake
        grid[pos.y][pos.x] = 'H';
      } else {
        // Body of the snake
        grid[pos.y][pos.x] = 'o';
      }
    }
  }
  
  // Draw the food
  if (food.IsAvailable()) {
    Position food_pos = food.GetPosition();
    if (IsValidPosition(food_pos)) {
      grid[food_pos.y][food_pos.x] = '*';
    }
  }
  
  // Draw the borders
  std::cout << "+" << std::string(width_, '-') << "+" << std::endl;
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << "|" << std::endl;
  }
  std::cout << "+" << std::string(width_, '-') << "+" << std::endl;
}

bool Map::IsValidPosition(const Position& position) const {
  return (position.x >= 0 && position.x < width_ &&
          position.y >= 0 && position.y < height_);
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}