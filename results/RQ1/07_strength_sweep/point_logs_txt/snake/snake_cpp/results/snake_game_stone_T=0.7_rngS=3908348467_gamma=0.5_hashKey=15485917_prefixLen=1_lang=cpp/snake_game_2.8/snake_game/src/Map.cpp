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

/**
 * @brief Constructs a new Map instance.
 * 
 * @param width The width of the map.
 * @param height The height of the map.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current game state.
 * 
 * This method renders the map with the snake and food positioned
 * according to their current states.
 */
void Map::Draw() const {
  // Create a 2D grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Mark the snake positions
  // Head is marked with 'O', body with '*'
  for (size_t i = 0; i < snake_.GetSegments().size(); ++i) {
    const auto& segment = snake_.GetSegments()[i];
    if (i == 0) {
      grid[segment.first][segment.second] = 'O';  // Snake head
    } else {
      grid[segment.first][segment.second] = '*';  // Snake body
    }
  }
  
  // Mark the food position
  if (food_.IsActive()) {
    const auto food_pos = food_.GetPosition();
    grid[food_pos.first][food_pos.second] = 'F';
  }
  
  // Draw the top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw each row of the grid
  for (int i = 0; i < height_; ++i) {
    std::cout << "#";  // Left border
    for (int j = 0; j < width_; ++j) {
      std::cout << grid[i][j];
    }
    std::cout << "#" << std::endl;  // Right border
  }
  
  // Draw the bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Checks if a position is within the map boundaries.
 * 
 * @param position The position to check.
 * @return True if the position is valid, false otherwise.
 */
bool Map::IsValidPosition(std::pair<int, int> position) const {
  return (position.first >= 0 && position.first < height_ &&
          position.second >= 0 && position.second < width_);
}