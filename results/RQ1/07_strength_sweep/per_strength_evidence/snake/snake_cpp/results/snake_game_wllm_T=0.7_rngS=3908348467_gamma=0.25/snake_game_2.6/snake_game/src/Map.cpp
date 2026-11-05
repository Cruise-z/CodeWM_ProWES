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
#include <sstream>
#include <string>

Map::Map() : width_(20), height_(20) {
  // Initialize the grid with empty spaces
  grid_.resize(height_, std::vector<char>(width_, ' '));
}

Map::Map(int width, int height) 
    : width_(width), height_(height) {
  // Validate dimensions
  if (width <= 0 || height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
  
  // Initialize the grid with empty spaces
  grid_.resize(height_, std::vector<char>(width_, ' '));
}

std::string Map::Draw() const {
  std::ostringstream oss;
  
  // Top border
  for (int i = 0; i < width_; ++i) {
    oss << "#";
  }
  oss << "\n";
  
  // Map content
  for (int y = 0; y < height_; ++y) {
    oss << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      oss << grid_[y][x];
    }
    oss << "#\n";  // Right border
  }
  
  // Bottom border
  for (int i = 0; i < width_; ++i) {
    oss << "#";
  }
  oss << "\n";
  
  return oss.str();
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Position& position) const {
  return (position.x >= 0 && position.x < width_ && 
          position.y >= 0 && position.y < height_);
}