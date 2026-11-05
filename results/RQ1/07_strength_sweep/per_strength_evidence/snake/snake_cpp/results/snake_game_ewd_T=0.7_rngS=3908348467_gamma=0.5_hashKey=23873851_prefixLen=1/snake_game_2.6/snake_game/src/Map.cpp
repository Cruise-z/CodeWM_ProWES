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

namespace snake_game {

Map::Map(int width, int height)
    : width_(width), height_(height) {
  if (width <= 0 || height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
}

void Map::Draw() const {
  // Create a 2D grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Mark snake body positions
  // For simplicity, we'll mark the snake's head differently
  auto snake_body = snake_.GetBody();
  if (!snake_body.empty()) {
    // Mark head
    auto head = snake_body.front();
    if (IsInBounds(head)) {
      grid[head.second][head.first] = 'O';
    }
    
    // Mark body segments
    for (size_t i = 1; i < snake_body.size(); ++i) {
      auto segment = snake_body[i];
      if (IsInBounds(segment)) {
        grid[segment.second][segment.first] = 'o';
      }
    }
  }
  
  // Mark food position
  auto food_pos = food_.GetPosition();
  if (IsInBounds(food_pos)) {
    grid[food_pos.second][food_pos.first] = 'F';
  }
  
  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << "\n";
  
  // Draw map content
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << "#\n";  // Right border
  }
  
  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << "\n";
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsInBounds(const Position& pos) const {
  return pos.first >= 0 && pos.first < width_ && 
         pos.second >= 0 && pos.second < height_;
}

}  // namespace snake_game