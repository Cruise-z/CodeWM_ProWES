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
      consumed_(false),
      rng_(std::random_device{}()),
      x_dist_(0, map_width - 1),
      y_dist_(0, map_height - 1) {
  // Initialize with a random position
  Generate(*reinterpret_cast<const Snake*>(nullptr));  // Pass dummy snake for initial generation
}

void Food::Generate(const Snake& snake) {
  // Reset consumed flag
  consumed_ = false;
  
  // Generate a new position until it doesn't overlap with the snake
  Point new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position = Point(x_dist_(rng_), y_dist_(rng_));
    
    // Check if the new position overlaps with any snake segment
    valid_position = std::none_of(
        snake.GetSegments().begin(),
        snake.GetSegments().end(),
        [&new_position](const Point& segment) {
          return segment.x == new_position.x && segment.y == new_position.y;
        });
  }
  
  position_ = new_position;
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