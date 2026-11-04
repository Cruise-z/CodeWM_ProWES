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
    : width_(width), height_(height) {
  // Initialize map with specified dimensions
  // Default dimensions are 20x20 if not provided
}

int Map::GetWidth() const {
  // Return the width of the map
  return width_;
}

int Map::GetHeight() const {
  // Return the height of the map
  return height_;
}

bool Map::IsWithinBounds(int x, int y) const {
  // Check if a given position is within the map boundaries
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::IsWithinBounds(const std::pair<int, int>& point) const {
  // Check if a given point is within the map boundaries
  return IsWithinBounds(point.first, point.second);
}

void Map::Draw() const {
  // Draw the game map (placeholder for rendering logic)
  // This is a simple ASCII representation for demonstration
  std::cout << "Map boundaries: " << width_ << "x" << height_ << "\n";
  std::cout << "Drawing map...\n";
}