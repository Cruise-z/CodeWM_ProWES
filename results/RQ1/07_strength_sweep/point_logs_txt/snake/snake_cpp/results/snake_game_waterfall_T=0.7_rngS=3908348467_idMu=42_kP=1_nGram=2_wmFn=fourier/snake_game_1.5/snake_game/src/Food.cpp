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

Food::Food() : position_(0, 0), active_(false) {}

void Food::Generate(int map_width, int map_height, const Snake& snake) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map_width - 1);
  std::uniform_int_distribution<> dis_y(0, map_height - 1);
  
  // Keep generating new positions until we find one that doesn't overlap with the snake
  bool valid_position = false;
  while (!valid_position) {
    // Generate random position
    int x = dis_x(gen);
    int y = dis_y(gen);
    
    // Check if this position overlaps with any snake segment
    valid_position = true;
    for (const auto& segment : snake.GetSegments()) {
      if (segment.x == x && segment.y == y) {
        valid_position = false;
        break;
      }
    }
    
    // If position is valid, set it and mark as active
    if (valid_position) {
      position_ = {x, y};
      active_ = true;
    }
  }
}

void Food::Consume() {
  active_ = false;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

void Food::SetPosition(const std::pair<int, int>& position) {
  position_ = position;
}

bool Food::IsActive() const {
  return active_;
}