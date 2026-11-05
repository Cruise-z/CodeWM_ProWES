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
  // Ensure map dimensions are positive
  if (width_ <= 0) width_ = 20;
  if (height_ <= 0) height_ = 20;
}

void Map::Draw() const {
  // Create a grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Mark snake positions
  // For simplicity, we'll mark the snake's head with 'O' and body with '*'
  // In a more detailed implementation, you might want to distinguish head from body
  for (size_t i = 0; i < snake_.GetBody().size(); ++i) {
    const auto& pos = snake_.GetBody()[i];
    if (IsInBounds(pos)) {
      if (i == 0) {
        grid[pos.second][pos.first] = 'O';  // Head
      } else {
        grid[pos.second][pos.first] = '*';  // Body
      }
    }
  }
  
  // Mark food position
  const auto& food_pos = food_.GetPosition();
  if (IsInBounds(food_pos)) {
    grid[food_pos.second][food_pos.first] = 'F';
  }
  
  // Draw the top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << "\n";
  
  // Draw the map content
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << "#\n";  // Right border
  }
  
  // Draw the bottom border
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
  return pos.first >= 0 && pos.first < width_ && pos.second >= 0 && pos.second < height_;
}

}  // namespace snake_game