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

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * Initializes the game map with given width and height dimensions.
 * The map defines the playable area for the snake and food.
 * 
 * @param width The width of the game map in grid cells.
 * @param height The height of the game map in grid cells.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the game map including the snake and food positions.
 * This method would typically be called to display the game state
 * to the player.
 */
void Map::Draw() const {
  // Create a 2D grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Mark snake positions
  // For simplicity, we'll mark the head differently
  auto snake_positions = snake_.GetBodyPositions();
  for (size_t i = 0; i < snake_positions.size(); ++i) {
    const auto& pos = snake_positions[i];
    if (i == 0) {
      // Head of the snake
      grid[pos.first][pos.second] = 'O';
    } else {
      // Body of the snake
      grid[pos.first][pos.second] = 'o';
    }
  }
  
  // Mark food position
  if (!food_.IsConsumed()) {
    auto food_pos = food_.GetPosition();
    grid[food_pos.first][food_pos.second] = '*';
  }
  
  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw map content
  for (int i = 0; i < height_; ++i) {
    std::cout << "#";  // Left border
    for (int j = 0; j < width_; ++j) {
      std::cout << grid[i][j];
    }
    std::cout << "#";  // Right border
    std::cout << std::endl;
  }
  
  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return int The width of the game map in grid cells.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return int The height of the game map in grid cells.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Validates whether a specified position lies within the playable area
 * of the game map.
 * 
 * @param position The position to check.
 * @return true if the position is within the map boundaries, false otherwise.
 */
bool Map::IsWithinBounds(const Position& position) const {
  return (position.first >= 0 && position.first < height_ &&
          position.second >= 0 && position.second < width_);
}

/**
 * @brief Checks if a given position is occupied by the snake.
 * 
 * Determines whether a specified position is currently occupied by
 * any segment of the snake.
 * 
 * @param position The position to check.
 * @param snake_positions Vector of positions occupied by the snake.
 * @return true if the position is occupied by the snake, false otherwise.
 */
bool Map::IsSnakeOccupied(const Position& position, 
                          const std::vector<Position>& snake_positions) const {
  for (const auto& snake_pos : snake_positions) {
    if (snake_pos == position) {
      return true;
    }
  }
  return false;
}