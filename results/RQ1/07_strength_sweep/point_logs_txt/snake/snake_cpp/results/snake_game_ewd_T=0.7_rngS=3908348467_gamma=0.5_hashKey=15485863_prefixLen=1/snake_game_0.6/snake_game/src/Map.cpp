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
  // Initialize map with specified dimensions
}

void Map::draw(const Snake& snake, const Food& food) const {
  // Create a grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Mark snake body segments
  for (size_t i = 0; i < snake.getBody().size(); ++i) {
    const Position& segment = snake.getBody()[i];
    if (i == 0) {
      // Head of the snake
      grid[segment.y][segment.x] = 'O';
    } else {
      // Body of the snake
      grid[segment.y][segment.x] = 'o';
    }
  }
  
  // Mark food
  const Position& food_pos = food.getPosition();
  grid[food_pos.y][food_pos.x] = '*';
  
  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw map content
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << "#";  // Right border
    std::cout << std::endl;
  }
  
  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}

bool Map::isValidPosition(const Position& position) const {
  return (position.x >= 0 && position.x < width_ &&
          position.y >= 0 && position.y < height_);
}

int Map::getWidth() const {
  return width_;
}

int Map::getHeight() const {
  return height_;
}