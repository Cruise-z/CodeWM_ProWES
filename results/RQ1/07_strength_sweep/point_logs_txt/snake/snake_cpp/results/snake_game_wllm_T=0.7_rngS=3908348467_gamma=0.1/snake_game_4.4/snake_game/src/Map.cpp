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
    : width_(width),
      height_(height) {
  // Ensure minimum dimensions
  if (width_ < 1) width_ = 1;
  if (height_ < 1) height_ = 1;
}

void Map::Draw() const {
  // Simple ASCII representation of the map
  // In a real implementation, this might involve more complex rendering
  std::cout << "Map drawing not implemented in this version." << std::endl;
}

bool Map::IsValidPosition(const Position& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}