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

Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Position& position) const {
  return (position.x >= 0 && position.x < width_ && 
          position.y >= 0 && position.y < height_);
}

void Map::Draw(const Snake& snake, const Food& food) const {
  // Create a 2D grid to represent the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw the snake
  for (size_t i = 0; i < snake.body_.size(); ++i) {
    const Position& segment = snake.body_[i];
    if (i == 0) {
      // Head of the snake
      grid[segment.y][segment.x] = 'O';
    } else {
      // Body of the snake
      grid[segment.y][segment.x] = 'o';
    }
  }
  
  // Draw the food
  Position food_pos = food.GetPosition();
  if (!food.IsConsumed()) {
    grid[food_pos.y][food_pos.x] = '*';
  }
  
  // Draw the borders
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  // Draw each row
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << "|" << std::endl;
  }
  
  // Draw bottom border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}