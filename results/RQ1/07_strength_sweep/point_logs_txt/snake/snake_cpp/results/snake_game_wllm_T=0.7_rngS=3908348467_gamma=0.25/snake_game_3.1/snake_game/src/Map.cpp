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

Map::Map() : width_(10), height_(10) {}

Map::Map(uint32_t width, uint32_t height) 
    : width_(width), height_(height) {}

void Map::Draw(const Snake& snake, const Food& food) const {
  // Create a grid to represent the game state
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, '.'));

  // Mark snake segments
  for (size_t i = 0; i < snake.segments_.size(); ++i) {
    const Position& seg = snake.segments_[i];
    if (i == 0) {
      // Head
      grid[seg.y][seg.x] = 'H';
    } else {
      // Body
      grid[seg.y][seg.x] = 'o';
    }
  }

  // Mark food
  if (!food.IsConsumed()) {
    Position food_pos = food.GetPosition();
    grid[food_pos.y][food_pos.x] = '*';
  }

  // Draw the grid
  for (uint32_t y = 0; y < height_; ++y) {
    for (uint32_t x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << '\n';
  }
  std::cout << '\n';
}

bool Map::IsWithinBounds(const Position& position) const {
  return (position.x >= 0 && position.x < static_cast<int32_t>(width_) &&
          position.y >= 0 && position.y < static_cast<int32_t>(height_));
}

uint32_t Map::GetWidth() const {
  return width_;
}

uint32_t Map::GetHeight() const {
  return height_;
}