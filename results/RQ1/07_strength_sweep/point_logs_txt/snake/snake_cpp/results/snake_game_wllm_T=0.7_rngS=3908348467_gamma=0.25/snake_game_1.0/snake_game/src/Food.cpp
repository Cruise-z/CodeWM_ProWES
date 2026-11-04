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
    : position_(position), is_consumed_(false) {}

void Food::Generate(const Snake& snake, const Map& map) {
  // Create a random device and generator
  std::random_device rd;
  std::mt19937 gen(rd());
  
  // Create distribution for valid positions
  std::uniform_int_distribution<> x_dist(0, static_cast<int>(map.GetWidth() - 1));
  std::uniform_int_distribution<> y_dist(0, static_cast<int>(map.GetHeight() - 1));
  
  Point new_position;
  bool valid_position = false;
  
  // Keep generating positions until we find one that's not on the snake
  while (!valid_position) {
    new_position = {x_dist(gen), y_dist(gen)};
    
    // Check if the new position is not occupied by the snake
    valid_position = true;
    for (const auto& segment : snake.GetPositions()) {
      if (segment == new_position) {
        valid_position = false;
        break;
      }
    }
    
    // Also ensure the position is within map bounds (should always be true
    // with our distributions, but good to double-check)
    if (valid_position && !map.IsWithinBounds(new_position)) {
      valid_position = false;
    }
  }
  
  // Set the new position and reset consumed status
  position_ = new_position;
  is_consumed_ = false;
}

void Food::Consume() {
  is_consumed_ = true;
}

bool Food::IsConsumed() const {
  return is_consumed_;
}

Point Food::GetPosition() const {
  return position_;
}