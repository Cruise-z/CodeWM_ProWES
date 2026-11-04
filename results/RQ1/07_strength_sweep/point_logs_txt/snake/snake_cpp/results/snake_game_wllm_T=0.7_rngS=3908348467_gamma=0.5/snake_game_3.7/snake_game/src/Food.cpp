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

Food::Food(uint16_t map_width, uint16_t map_height)
    : position_(0, 0),
      rng_(std::random_device{}()),
      dist_x_(0, map_width - 1),
      dist_y_(0, map_height - 1) {
  // Generate initial food position
  generate({}, map_width, map_height);
}

Food::Food(const Position& position)
    : position_(position),
      rng_(std::random_device{}()),
      dist_x_(0, 0),
      dist_y_(0, 0) {
  // Initialize with fixed position
}

void Food::generate(const Snake& snake, uint16_t map_width, uint16_t map_height) {
  // Simple approach: keep generating until we find a non-colliding position
  Position new_position;
  bool valid_position = false;
  
  // Try up to 100 times to find a valid position
  for (int attempts = 0; attempts < 100 && !valid_position; ++attempts) {
    new_position = Position(dist_x_(rng_), dist_y_(rng_));
    
    // Check if this position collides with any snake segment
    valid_position = true;
    for (const auto& segment : snake.get_body()) {
      if (segment.x == new_position.x && segment.y == new_position.y) {
        valid_position = false;
        break;
      }
    }
    
    // Also ensure position is within map bounds
    if (valid_position && (new_position.x >= map_width || new_position.y >= map_height)) {
      valid_position = false;
    }
  }
  
  // If we couldn't find a good position after many attempts, just use the first one
  if (!valid_position) {
    new_position = Position(0, 0);
  }
  
  position_ = new_position;
}

Position Food::consume() {
  Position consumed_position = position_;
  // Reset position to invalid state after consumption
  position_ = Position(-1, -1);
  return consumed_position;
}

Position Food::get_position() const {
  return position_;
}

bool Food::is_at_position(const Position& position) const {
  return position_.x == position.x && position_.y == position.y;
}