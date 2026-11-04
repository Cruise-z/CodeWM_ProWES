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

Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {
  // Initialize map with default dimensions
}

void Map::Draw() const {
  // Placeholder for drawing logic
  // In a real implementation, this would render the map
  std::cout << "Drawing map with dimensions: " << width_ << "x" << height_ << std::endl;
}

uint16_t Map::GetWidth() const {
  return width_;
}

uint16_t Map::GetHeight() const {
  return height_;
}

bool Map::IsValidPosition(const Position& position) const {
  return (position.x >= 0 && position.x < static_cast<int16_t>(width_) &&
          position.y >= 0 && position.y < static_cast<int16_t>(height_));
}