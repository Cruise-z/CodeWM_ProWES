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
    : width_(width),
      height_(height) {
  // Validate dimensions
  if (width_ <= 0 || height_ <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
}

void Map::Draw() const {
  // Create a simple grid representation
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      // Print border
      if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
        std::cout << "#";
      } else {
        std::cout << " ";
      }
    }
    std::cout << "\n";
  }
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::IsOccupiedBySnake(const std::pair<int, int>& position, const Snake& snake) const {
  // Check if any segment of the snake occupies this position
  auto snake_body = snake.GetBody();
  for (const auto& segment : snake_body) {
    if (segment.x == position.first && segment.y == position.second) {
      return true;
    }
  }
  return false;
}