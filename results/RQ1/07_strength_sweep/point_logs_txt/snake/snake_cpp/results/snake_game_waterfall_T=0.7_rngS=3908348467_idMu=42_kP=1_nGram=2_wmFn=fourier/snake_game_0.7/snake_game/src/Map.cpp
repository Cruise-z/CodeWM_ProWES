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

Map::Map() : bounds_({.width = 20, .height = 20}) {
  // Default constructor with standard map size
}

Map::Map(MapBounds bounds) : bounds_(bounds) {
  // Constructor with custom map bounds
}

void Map::Draw() const {
  // Placeholder for drawing logic
  // In a real implementation, this would render the map
  std::cout << "Drawing map with bounds: " << bounds_.width << "x" << bounds_.height << std::endl;
}

MapBounds Map::GetBounds() const {
  return bounds_;
}

bool Map::IsWithinBounds(Position position) const {
  return (position.x >= 0 && position.x < static_cast<int16_t>(bounds_.width) &&
          position.y >= 0 && position.y < static_cast<int16_t>(bounds_.height));
}