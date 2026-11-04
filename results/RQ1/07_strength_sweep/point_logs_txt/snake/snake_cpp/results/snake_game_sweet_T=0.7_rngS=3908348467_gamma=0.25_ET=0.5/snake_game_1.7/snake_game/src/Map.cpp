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

Map::Map()
    : size_{100, 100} {}  // Default map size

Map::Map(const MapSize& size)
    : size_(size) {}

void Map::Draw() const {
  // Simple ASCII representation of the map
  // In a real implementation, this might involve more sophisticated rendering
  std::cout << "Map boundaries: " << size_.width << "x" << size_.height << std::endl;
}

MapSize Map::GetSize() const {
  return size_;
}

bool Map::IsWithinBounds(const Position& pos) const {
  return (pos.x >= 0 && pos.x < static_cast<int32_t>(size_.width) &&
          pos.y >= 0 && pos.y < static_cast<int32_t>(size_.height));
}