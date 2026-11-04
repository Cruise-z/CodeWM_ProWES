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

Map::Map(uint32_t width, uint32_t height)
    : width_(width),
      height_(height) {
  // Ensure minimum map dimensions
  if (width_ == 0) width_ = 1;
  if (height_ == 0) height_ = 1;
}

uint32_t Map::GetWidth() const {
  return width_;
}

uint32_t Map::GetHeight() const {
  return height_;
}

bool Map::IsValidPoint(const Point& point) const {
  return (point.x >= 0 && point.x < static_cast<int32_t>(width_) &&
          point.y >= 0 && point.y < static_cast<int32_t>(height_));
}

void Map::Draw() const {
  // In a headless environment, we simply log the map dimensions
  // A real implementation would render the game state to a display
  std::cout << "Drawing map of size " << width_ << "x" << height_ << "\n";
}