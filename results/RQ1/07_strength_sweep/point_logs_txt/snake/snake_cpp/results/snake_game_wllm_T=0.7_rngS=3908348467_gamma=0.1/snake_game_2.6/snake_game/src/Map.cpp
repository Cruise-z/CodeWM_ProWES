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
#include <utility>

Map::Map(int width, int height) : width_(width), height_(height) {
  // Constructor initializes map dimensions
}

bool Map::is_within_boundaries(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  
  // Check if position is within map boundaries
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

void Map::draw(const std::vector<std::pair<int, int>>& snake_positions,
               const std::pair<int, int>& food_position) const {
  // Create a grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Mark snake positions
  for (size_t i = 0; i < snake_positions.size(); ++i) {
    const auto& pos = snake_positions[i];
    if (is_within_boundaries(pos)) {
      if (i == 0) {
        // Head of snake
        grid[pos.second][pos.first] = 'H';
      } else {
        // Body of snake
        grid[pos.second][pos.first] = 'o';
      }
    }
  }
  
  // Mark food position
  if (is_within_boundaries(food_position)) {
    grid[food_position.second][food_position.first] = 'F';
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

int Map::get_width() const {
  return width_;
}

int Map::get_height() const {
  return height_;
}