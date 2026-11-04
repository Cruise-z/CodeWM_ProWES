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

Food::Food(uint32_t map_width, uint32_t map_height)
    : position_(0, 0),
      consumed_(true),  // Initially mark as consumed so it gets generated on first use
      rng_(std::random_device{}()),
      dist_x_(0, map_width - 1),
      dist_y_(0, map_height - 1) {
  // Constructor initializes random number generator and distributions
  // The food is initially marked as consumed so it will be generated on first use
}

void Food::Generate(const Snake& snake) {
  // Generate a new position for food that doesn't overlap with the snake
  bool valid_position = false;
  Point new_position;
  
  while (!valid_position) {
    // Generate random coordinates within map bounds
    new_position = Point(dist_x_(rng_), dist_y_(rng_));
    
    // Check if the new position overlaps with any snake segment
    valid_position = std::none_of(
        snake.GetSegments().begin(),
        snake.GetSegments().end(),
        [&new_position](const Point& segment) {
          return segment.x == new_position.x && segment.y == new_position.y;
        });
  }
  
  // Set the new position and mark as not consumed
  position_ = new_position;
  consumed_ = false;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}

void Food::Consume() {
  consumed_ = true;
}