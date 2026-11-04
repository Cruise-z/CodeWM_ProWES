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

Map::Map() : bounds_(), grid_(bounds_.height, std::vector<char>(bounds_.width, ' ')) {}

Map::Map(const MapBounds& bounds) : bounds_(bounds), grid_(bounds_.height, std::vector<char>(bounds_.width, ' ')) {}

void Map::Draw() const {
  // Clear screen (platform-specific)
  #ifdef _WIN32
    system("cls");
  #else
    system("clear");
  #endif
  
  // Draw top border
  std::cout << "+";
  for (int i = 0; i < bounds_.width; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  // Draw map content
  for (int y = 0; y < bounds_.height; ++y) {
    std::cout << "|";
    for (int x = 0; x < bounds_.width; ++x) {
      std::cout << grid_[y][x];
    }
    std::cout << "|" << std::endl;
  }
  
  // Draw bottom border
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

bool Map::IsOccupiedBySnake(const Point& point, const Snake& snake) const {
  for (const auto& segment : snake.GetSegments()) {
    if (segment.x == point.x && segment.y == point.y) {
      return true;
    }
  }
  return false;
}