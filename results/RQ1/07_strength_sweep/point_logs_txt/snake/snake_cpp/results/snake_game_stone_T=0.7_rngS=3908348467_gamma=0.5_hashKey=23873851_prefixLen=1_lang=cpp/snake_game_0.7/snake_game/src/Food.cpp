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
#include <stdexcept>

Food::Food(int32_t map_width, int32_t map_height)
    : position_(0, 0),
      consumed_(true),
      map_width_(map_width),
      map_height_(map_height),
      rng_(std::random_device{}()),
      dist_x_(0, map_width - 1),
      dist_y_(0, map_height - 1) {
}

void Food::Generate(const Snake& snake) {
  // Generate a new position for food that doesn't overlap with the snake
  Point new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    // Generate random position
    new_position = Point(dist_x_(rng_), dist_y_(rng_));
    
    // Check if this position is occupied by the snake
    valid_position = true;
    for (const auto& segment : snake.GetSegments()) {
      if (segment.x == new_position.x && segment.y == new_position.y) {
        valid_position = false;
        break;
      }
    }
  }
  
  position_ = new_position;
  consumed_ = false;
}

Point Food::Consume() {
  if (consumed_) {
    throw std::runtime_error("Cannot consume already consumed food");
  }
  
  Point consumed_position = position_;
  consumed_ = true;
  return consumed_position;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}