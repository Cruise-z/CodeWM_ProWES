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
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Creates a game map with standard width and height suitable for
 * typical snake gameplay. The map is initialized with fixed boundaries.
 */
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Constructs a new Map instance with custom dimensions.
 * 
 * Creates a game map with specified width and height.
 * 
 * @param width The width of the map in grid cells.
 * @param height The height of the map in grid cells.
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the map with its boundaries and any active game elements
 * such as the snake and food. This method is typically called during
 * the game loop to display the current game state.
 */
void Map::Draw() const {
  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw middle part
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";  // Empty space inside
    }
    std::cout << "#" << std::endl;  // Right border
  }
  
  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Validates whether the specified coordinates fall within the valid
 * playing area of the map.
 * 
 * @param position The (x, y) coordinates to check.
 * @return true if position is within map boundaries, false otherwise.
 */
bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * Returns the horizontal dimension of the game map in grid cells.
 * 
 * @return int Width of the map.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * Returns the vertical dimension of the game map in grid cells.
 * 
 * @return int Height of the map.
 */
int Map::GetHeight() const {
  return height_;
}