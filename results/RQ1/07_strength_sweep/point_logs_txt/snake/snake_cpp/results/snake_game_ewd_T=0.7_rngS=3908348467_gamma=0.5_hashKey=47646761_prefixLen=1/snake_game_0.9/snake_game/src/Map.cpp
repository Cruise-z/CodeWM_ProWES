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
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
  // Ensure positive dimensions
  if (width_ <= 0) width_ = 1;
  if (height_ <= 0) height_ = 1;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * 
 * @param point The point to check.
 * @return true if the point is within the map, false otherwise.
 */
bool Map::IsWithinBounds(const Point& point) const {
  return (point.first >= 0 && point.first < width_ &&
          point.second >= 0 && point.second < height_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the map.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the map.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method would typically render the map to the screen or console,
 * showing the snake, food, and boundaries.
 */
void Map::Draw() const {
  // Create a simple ASCII representation of the map
  // For demonstration purposes, we'll just print a border
  std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";
    }
    std::cout << "|" << std::endl;
  }
  
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}