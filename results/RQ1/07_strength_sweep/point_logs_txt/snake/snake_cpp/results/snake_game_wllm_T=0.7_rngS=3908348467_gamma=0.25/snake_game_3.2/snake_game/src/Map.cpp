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

Map::Map(int width, int height) : width_(width), height_(height) {
  // Ensure minimum dimensions
  if (width_ <= 0) width_ = 20;
  if (height_ <= 0) height_ = 20;
}

void Map::Draw() const {
  // Create a simple grid representation for visualization
  // In a real implementation, this might involve more complex rendering
  std::cout << "Drawing map " << width_ << "x" << height_ << std::endl;
  // Placeholder for actual drawing logic
  // Could print a grid or call graphics rendering functions
}

bool Map::IsValidPosition(Position position) const {
  return (position.x >= 0 && position.x < width_ && 
          position.y >= 0 && position.y < height_);
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}