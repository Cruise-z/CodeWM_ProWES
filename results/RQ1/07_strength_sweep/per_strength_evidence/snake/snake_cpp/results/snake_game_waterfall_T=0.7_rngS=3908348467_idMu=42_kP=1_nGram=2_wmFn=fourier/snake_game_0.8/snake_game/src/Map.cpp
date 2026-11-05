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

Map::Map() : bounds_{20, 20} {
  // Default map size is 20x20
}

Map::Map(MapBounds bounds) : bounds_(bounds) {
  // Constructor with custom bounds
}

void Map::Draw() const {
  // Placeholder for drawing logic
  // In a real implementation, this would render the map to console or graphics
  std::cout << "Drawing map with bounds (" << bounds_.width << ", " << bounds_.height << ")\n";
}

MapBounds Map::GetBounds() const {
  return bounds_;
}

bool Map::IsWithinBounds(Position position) const {
  return (position.x >= 0 && position.x < bounds_.width &&
          position.y >= 0 && position.y < bounds_.height);
}