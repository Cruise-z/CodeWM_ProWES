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
    : width_(width), height_(height) {}

void Map::Draw() const {
  // Create a simple representation of the map
  std::cout << "Map dimensions: " << width_ << "x" << height_ << "\n";
  // In a more complete implementation, this would draw the actual game state
  // including snake and food positions
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const std::pair<int, int>& point) const {
  return (point.first >= 0 && point.first < width_ &&
          point.second >= 0 && point.second < height_);
}