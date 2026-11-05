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
    : width_(width), height_(height) {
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
  const auto& segments = snake.GetSegments();
  for (size_t i = 0; i < segments.size(); ++i) {
    const Point& segment = segments[i];
    if (i == 0) {
      // Draw head differently
      display_grid[segment.y][segment.x] = 'O';
    } else {
      // Draw body
      display_grid[segment.y][segment.x] = 'o';
    }
  }
  
  // Draw the food
  Point food_pos = food.GetPosition();
  if (food.IsPositioned()) {
    display_grid[food_pos.y][food_pos.x] = '*';
  }
  
  // Print the top border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  // Print each row of the map
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      std::cout << display_grid[y][x];
    }
    std::cout << "|" << std::endl;
  }
  
  // Print the bottom border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Point& point) const {
  return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}

bool Map::IsCollisionWithSnake(const Point& point, const Snake& snake) const {
  const auto& segments = snake.GetSegments();
  return std::any_of(segments.begin(), segments.end(),
                     [&point](const Point& segment) { return segment.x == point.x && segment.y == point.y; });
}