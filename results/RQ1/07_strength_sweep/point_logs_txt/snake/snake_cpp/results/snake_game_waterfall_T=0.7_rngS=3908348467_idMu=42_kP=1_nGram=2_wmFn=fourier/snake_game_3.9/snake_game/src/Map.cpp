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

Map::Map(std::pair<int, int> dimensions) : dimensions_(dimensions) {}

void Map::Draw() const {
  // This is a placeholder implementation for drawing the map
  // In a real implementation, this might render the map to a console or graphical interface
  // For now, we'll just print dimensions as a simple visualization
  std::cout << "Drawing map with dimensions: (" << dimensions_.first << ", " << dimensions_.second << ")" << std::endl;
}

std::pair<int, int> Map::GetDimensions() const {
  return dimensions_;
}

bool Map::IsWithinBounds(std::pair<int, int> position) const {
  return (position.first >= 0 && position.first < dimensions_.first &&
          position.second >= 0 && position.second < dimensions_.second);
}