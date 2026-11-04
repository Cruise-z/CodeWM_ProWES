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
#include <iomanip>

Map::Map(int width, int height) 
    : width_(width), 
      height_(height) {
  // Initialize the grid with empty spaces
  grid_.resize(height_);
  for (auto& row : grid_) {
    row.resize(width_, ' ');
  }
}

void Map::Draw(const Snake& snake, const Food& food) const {
  // Create a copy of the grid to draw on
  std::vector<std::vector<char>> display_grid = grid_;
  
  // Draw the snake
  for (size_t i = 0; i < snake.GetSize(); ++i) {
    Point segment = snake.GetHeadPosition();
    if (i > 0) {
      // For body segments, get them from the snake
      // This requires modification to Snake class to support indexed access
      // For now, we'll just mark the head
      segment = snake.GetHeadPosition();  // Simplified - real implementation would track all segments
    }
    
    if (IsWithinBounds(segment)) {
      display_grid[segment.y][segment.x] = 'O';  // Snake head
    }
  }
  
  // Draw the food
  if (food.IsAvailable()) {
    Point food_pos = food.GetPosition();
    if (IsWithinBounds(food_pos)) {
      display_grid[food_pos.y][food_pos.x] = '*';
    }
  }
  
  // Print the grid
  std::cout << "\n+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+\n";
  
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      std::cout << display_grid[y][x];
    }
    std::cout << "|\n";
  }
  
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+\n";
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Point& position) const {
  return (position.x >= 0 && position.x < width_ && 
          position.y >= 0 && position.y < height_);
}

bool Map::IsCollisionWithSnake(const Point& position, const Snake& snake) const {
  // This is a simplified version that checks only the head
  // In a full implementation, we would check all snake segments
  return IsWithinBounds(position) && 
         (position.x == snake.GetHeadPosition().x) && 
         (position.y == snake.GetHeadPosition().y);
}