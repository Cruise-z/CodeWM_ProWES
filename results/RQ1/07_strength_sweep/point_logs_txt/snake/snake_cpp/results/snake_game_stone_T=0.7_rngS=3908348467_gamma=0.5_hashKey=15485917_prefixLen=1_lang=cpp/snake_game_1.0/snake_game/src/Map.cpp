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
      height_(height),
      grid_(height, std::vector<char>(width, ' ')) {
  // Initialize the grid with empty spaces
}

void Map::Draw() const {
  // Draw top border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+\n";

  // Draw each row of the grid
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      std::cout << grid_[y][x];
    }
    std::cout << "|\n";
  }

  // Draw bottom border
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

bool Map::IsValidPosition(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::IsSnakeOccupied(const std::pair<int, int>& position, const Snake& snake) const {
  // Convert pair to Position for comparison
  Position pos(position.first, position.second);
  
  // Check if any snake segment occupies this position
  auto body = snake.GetBody();
  for (const auto& segment : body) {
    if (segment.x == pos.x && segment.y == pos.y) {
      return true;
    }
  }
  return false;
}

bool Map::IsFoodOccupied(const std::pair<int, int>& position, const Food& food) const {
  // Convert pair to Position for comparison
  Position pos(position.first, position.second);
  
  // Get food position
  auto food_pos = food.GetPosition();
  return (food_pos.first == pos.x && food_pos.second == pos.y);
}