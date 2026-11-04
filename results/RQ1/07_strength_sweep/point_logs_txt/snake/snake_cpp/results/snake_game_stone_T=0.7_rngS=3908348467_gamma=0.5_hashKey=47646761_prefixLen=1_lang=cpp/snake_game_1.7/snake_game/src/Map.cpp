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

Map::Map(int32_t width, int32_t height)
    : width_(width),
      height_(height) {
  // Ensure minimum dimensions
  if (width_ <= 0) width_ = 20;
  if (height_ <= 0) height_ = 20;
}

void Map::Draw() const {
  // Placeholder for drawing logic
  // In a real implementation, this would render the map
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

int32_t Map::GetWidth() const {
  return width_;
}

int32_t Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(Position pos) const {
  return (pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_);
}

bool Map::IsOccupiedBySnake(Position pos, const Snake& snake) const {
  // Check if any segment of the snake occupies this position
  for (const auto& segment : snake.GetBody()) {
    if (segment.x == pos.x && segment.y == pos.y) {
      return true;
    }
  }
  return false;
}