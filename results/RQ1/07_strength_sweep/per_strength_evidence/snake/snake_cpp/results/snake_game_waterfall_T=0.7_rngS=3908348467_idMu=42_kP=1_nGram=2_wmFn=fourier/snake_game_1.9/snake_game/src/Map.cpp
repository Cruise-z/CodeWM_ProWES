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

Map::Map(std::uint32_t width, std::uint32_t height)
    : width_(width),
      height_(height) {
  // Initialize the grid with empty spaces
  grid_.resize(height_);
  for (auto& row : grid_) {
    row.resize(width_, ' ');
  }
}

std::uint32_t Map::GetWidth() const {
  return width_;
}

std::uint32_t Map::GetHeight() const {
  return height_;
}

bool Map::IsValidPosition(const Position& position) const {
  return (position.x >= 0 && position.x < static_cast<std::int32_t>(width_) &&
          position.y >= 0 && position.y < static_cast<std::int32_t>(height_));
}

bool Map::IsOccupied(const Position& position, const Snake& snake) const {
  // Check if position is within map bounds
  if (!IsValidPosition(position)) {
    return true;  // Treat invalid positions as occupied
  }

  // Check if any snake segment occupies this position
  for (const auto& segment : snake.GetBody()) {
    if (segment == position) {
      return true;
    }
  }
  
  return false;
}

void Map::Draw() const {
  // Create a copy of the grid to draw the current state
  std::vector<std::vector<char>> display_grid = grid_;
  
  // Draw the snake
  const auto& snake_body = snake_.GetBody();
  if (!snake_body.empty()) {
    // Draw snake head
    const Position& head = snake_body.front();
    if (IsValidPosition(head)) {
      display_grid[head.y][head.x] = 'O';
    }
    
    // Draw snake body segments (excluding head)
    for (size_t i = 1; i < snake_body.size(); ++i) {
      const Position& segment = snake_body[i];
      if (IsValidPosition(segment)) {
        display_grid[segment.y][segment.x] = 'o';
      }
    }
  }
  
  // Draw the food
  if (food_.IsActive()) {
    Position food_pos = food_.GetPosition();
    if (IsValidPosition(food_pos)) {
      display_grid[food_pos.y][food_pos.x] = '*';
    }
  }
  
  // Print the grid with borders
  // Top border
  std::cout << "+";
  for (std::uint32_t i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+\n";
  
  // Grid content
  for (std::uint32_t y = 0; y < height_; ++y) {
    std::cout << "|";
    for (std::uint32_t x = 0; x < width_; ++x) {
      std::cout << display_grid[y][x];
    }
    std::cout << "|\n";
  }
  
  // Bottom border
  std::cout << "+";
  for (std::uint32_t i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+\n";
}