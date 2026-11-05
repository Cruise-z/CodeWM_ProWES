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
      is_available_(false),
      map_width_(map_width),
      map_height_(map_height),
      rng_(std::random_device{}()),
      x_dist_(0, map_width_ - 1),
      y_dist_(0, map_height_ - 1) {
  // Initially no food is available
  is_available_ = false;
}

void Food::Generate(const Snake& snake) {
  if (is_available_) {
    // If food is already available, we don't regenerate it
    return;
  }

  // Keep generating new positions until we find one that doesn't overlap with the snake
  Point new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    // Generate random position within map bounds
    new_position = Point(x_dist_(rng_), y_dist_(rng_));
    
    // Check if this position overlaps with any snake segment
    valid_position = std::none_of(
        snake.GetSegments().begin(),
        snake.GetSegments().end(),
        [&new_position](const Point& segment) {
          return segment.x == new_position.x && segment.y == new_position.y;
        });
  }
  
  position_ = new_position;
  is_available_ = true;
}

bool Food::Consume() {
  if (is_available_) {
    is_available_ = false;
    return true;
  }
  return false;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsAvailable() const {
  return is_available_;
}