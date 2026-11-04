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
  // Ensure minimum dimensions
  if (width_ < 1) width_ = 1;
  if (height_ < 1) height_ = 1;
}

void Map::draw(const Snake& snake, const Food& food) const {
  // Create a 2D grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw snake body (excluding head)
  for (size_t i = 1; i < snake.getBody().size(); ++i) {
    const Position& segment = snake.getBody()[i];
    if (isValidPosition(segment)) {
      grid[segment.y][segment.x] = 'o';
    }
  }
  
  // Draw snake head
  Position head_pos = snake.getHeadPosition();
  if (isValidPosition(head_pos)) {
    grid[head_pos.y][head_pos.x] = 'O';
  }
  
  // Draw food
  Position food_pos = food.getPosition();
  if (isValidPosition(food_pos)) {
    grid[food_pos.y][food_pos.x] = '*';
  }
  
  // Print the grid
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << "|" << std::endl;
  }
  
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}

bool Map::isValidPosition(const Position& position) const {
  return position.x >= 0 && position.x < width_ &&
         position.y >= 0 && position.y < height_;
}

int Map::getWidth() const {
  return width_;
}

int Map::getHeight() const {
  return height_;
}