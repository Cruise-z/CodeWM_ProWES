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
#include <algorithm>
#include <random>

Food::Food() : is_available_(false) {
  // Food is initially not available
}

void Food::Generate(const Map& map, const Snake& snake) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
  
  Position new_position;
  bool valid_position = false;
  
  // Keep generating positions until we find one that doesn't collide with snake
  while (!valid_position) {
    new_position = {static_cast<int16_t>(x_dist(gen)), 
                    static_cast<int16_t>(y_dist(gen))};
    
    // Check if the position is within bounds
    if (!map.IsWithinBounds(new_position)) {
      continue;
    }
    
    // Check if the position collides with any snake segment
    valid_position = true;
    for (const auto& segment : snake.GetBody()) {
      if (segment == new_position) {
        valid_position = false;
        break;
      }
    }
  }
  
  // Set the generated position and mark food as available
  position_ = new_position;
  is_available_ = true;
}

void Food::Consume() {
  // Mark food as consumed
  is_available_ = false;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsAvailable() const {
  return is_available_;
}

void Food::SetPosition(const Position& position) {
  position_ = position;
}