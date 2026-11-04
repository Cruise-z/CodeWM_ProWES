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

#include "Food.h"
#include <random>

Food::Food(const Point& position)
    : position_(position), consumed_(false) {}

void Food::Generate(const Snake& snake, const Map& map) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, static_cast<int>(map.GetWidth()) - 1);
  static std::uniform_int_distribution<> dis_y(0, static_cast<int>(map.GetHeight()) - 1);
  
  // Keep generating new positions until we find one that doesn't collide with snake
  Point new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position = {dis_x(gen), dis_y(gen)};
    
    // Check if the new position is within bounds
    if (!map.IsWithinBounds(new_position)) {
      continue;
    }
    
    // Check if the new position collides with any snake segment
    bool collision = false;
    for (const auto& segment : snake.GetPositions()) {
      if (segment == new_position) {
        collision = true;
        break;
      }
    }
    
    // If no collision, this is a valid position
    if (!collision) {
      valid_position = true;
    }
  }
  
  // Set the new position and mark as not consumed
  position_ = new_position;
  consumed_ = false;
}

void Food::Consume() {
  consumed_ = true;
}

bool Food::IsConsumed() const {
  return consumed_;
}

Point Food::GetPosition() const {
  return position_;
}