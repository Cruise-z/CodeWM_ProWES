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
#include "Snake.h"
#include "Food.h"
#include <iostream>
#include <vector>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
  // Initialize map with given dimensions
}

void Map::Draw(const Snake& snake, const Food& food) const {
  // Create a grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw snake
  const auto& body = snake.GetBody();
  for (size_t i = 0; i < body.size(); ++i) {
    const auto& segment = body[i];
    // Head is marked with 'O', body with 'o'
    if (i == 0) {
      grid[segment.second][segment.first] = 'O';
    } else {
      grid[segment.second][segment.first] = 'o';
    }
  }
  
  // Draw food
  if (food.IsAlive()) {
    auto food_pos = food.GetPosition();
    grid[food_pos.second][food_pos.first] = '*';
  }
  
  // Draw borders
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
        // Draw border characters
        if (x == 0 && y == 0) {
          std::cout << '+';
        } else if (x == width_ - 1 && y == 0) {
          std::cout << '+';
        } else if (x == 0 && y == height_ - 1) {
          std::cout << '+';
        } else if (x == width_ - 1 && y == height_ - 1) {
          std::cout << '+';
        } else if (x == 0 || x == width_ - 1) {
          std::cout << '|';
        } else {
          std::cout << '-';
        }
      } else {
        // Draw content
        std::cout << grid[y][x];
      }
    }
    std::cout << '\n';
  }
  std::cout << std::endl;
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsInBounds(const Position& position) const {
  return position.first >= 0 && 
         position.first < width_ && 
         position.second >= 0 && 
         position.second < height_;
}