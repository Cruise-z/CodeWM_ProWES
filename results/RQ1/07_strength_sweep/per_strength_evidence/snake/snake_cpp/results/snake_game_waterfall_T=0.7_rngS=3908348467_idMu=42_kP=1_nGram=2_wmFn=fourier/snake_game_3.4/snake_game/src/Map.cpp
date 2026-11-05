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

Map::Map(int width, int height)
    : width_(width), height_(height) {}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Point& point) const {
  return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}

void Map::Draw(const Snake& snake, const Food& food) const {
  // Create a 2D grid to represent the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, '.'));

  // Place the snake on the grid
  for (size_t i = 0; i < snake.segments_.size(); ++i) {
    const Point& segment = snake.segments_[i];
    if (IsWithinBounds(segment)) {
      if (i == 0) {
        // Head of the snake
        grid[segment.y][segment.x] = 'H';
      } else {
        // Body of the snake
        grid[segment.y][segment.x] = 'o';
      }
    }
  }

  // Place the food on the grid
  const Point& food_pos = food.GetPosition();
  if (IsWithinBounds(food_pos)) {
    grid[food_pos.y][food_pos.x] = '*';
  }

  // Print the grid
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << std::endl;
  }
  std::cout << std::endl;
}