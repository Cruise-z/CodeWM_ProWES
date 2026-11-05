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

#include "Snake.h"
#include <stdexcept>

Snake::Snake() : current_direction_(Direction::RIGHT) {
  // Initialize snake with one segment at the origin
  segments_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
  // Store the current head position
  Position head = segments_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      head.y -= 1;
      break;
    case Direction::DOWN:
      head.y += 1;
      break;
    case Direction::LEFT:
      head.x -= 1;
      break;
    case Direction::RIGHT:
      head.x += 1;
      break;
  }
  
  // Add new head position to front
  segments_.insert(segments_.begin(), head);
  
  // Update current direction
  current_direction_ = direction;
}

void Snake::Grow() {
  // Get the tail position
  Position tail = segments_.back();
  
  // Add a new segment at the tail position
  segments_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    throw std::runtime_error("Snake has no segments");
  }
  return segments_.front();
}

uint32_t Snake::GetSize() const {
  return static_cast<uint32_t>(segments_.size());
}