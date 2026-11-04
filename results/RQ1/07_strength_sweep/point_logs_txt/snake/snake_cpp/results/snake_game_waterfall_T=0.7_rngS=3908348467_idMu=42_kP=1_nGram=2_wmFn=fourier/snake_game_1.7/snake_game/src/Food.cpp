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

Food::Food() : position_({0, 0}) {}

void Food::Generate(size_t map_width, size_t map_height, const Snake& snake) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, static_cast<int>(map_width) - 1);
  std::uniform_int_distribution<> y_dist(0, static_cast<int>(map_height) - 1);
  
  // Generate random position until we find one that doesn't collide with snake
  bool valid_position = false;
  while (!valid_position) {
    position_ = {x_dist(gen), y_dist(gen)};
    valid_position = true;
    
    // Check if generated position collides with any snake segment
    for (const auto& segment : snake.GetSegments()) {
      if (segment.x == position_.first && segment.y == position_.second) {
        valid_position = false;
        break;
      }
    }
  }
}

bool Food::IsConsumed(const Snake& snake) const {
  return snake.GetHeadPosition().x == position_.first && 
         snake.GetHeadPosition().y == position_.second;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

void Food::SetPosition(const std::pair<int, int>& position) {
  position_ = position;
}