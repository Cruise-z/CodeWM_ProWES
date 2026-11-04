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

Map::Map() : bounds_(20, 20) {}

Map::Map(const MapBounds& bounds) : bounds_(bounds) {}

void Map::Draw() const {
  // Simple ASCII representation of the map
  // Top border
  std::cout << "+";
  for (int i = 0; i < bounds_.width; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  // Map content
  for (int y = 0; y < bounds_.height; ++y) {
    std::cout << "|";
    for (int x = 0; x < bounds_.width; ++x) {
      std::cout << " ";
    }
    std::cout << "|" << std::endl;
  }
  
  // Bottom border
  std::cout << "+";
  for (int i = 0; i < bounds_.width; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}

MapBounds Map::GetBounds() const {
  return bounds_;
}

bool Map::IsWithinBounds(const Point& point) const {
  return (point.x >= 0 && point.x < bounds_.width && 
          point.y >= 0 && point.y < bounds_.height);
}

bool Map::IsAtEdge(const Point& point) const {
  return (point.x == 0 || point.x == bounds_.width - 1 ||
          point.y == 0 || point.y == bounds_.height - 1);
}