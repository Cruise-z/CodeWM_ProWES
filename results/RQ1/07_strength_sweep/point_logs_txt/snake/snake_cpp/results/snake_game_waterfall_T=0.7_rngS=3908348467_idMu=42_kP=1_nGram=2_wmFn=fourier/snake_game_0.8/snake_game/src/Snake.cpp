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

Snake::Snake() : direction_(Direction::RIGHT) {
  // Initialize snake with one segment at the origin
  segments_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
  Position new_head = segments_.front();
  switch (direction_) {
    case Direction::UP:
      new_head.y -= 1;
      break;
    case Direction::DOWN:
      new_head.y += 1;
      break;
    case Direction::LEFT:
      new_head.x -= 1;
      break;
    case Direction::RIGHT:
      new_head.x += 1;
      break;
  }
  
  // Insert new head position at the beginning of segments
  segments_.insert(segments_.begin(), new_head);
}

void Snake::Grow() {
  // Add a new segment at the tail (last segment)
  if (!segments_.empty()) {
    segments_.push_back(segments_.back());
  }
}

Position Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    throw std::runtime_error("Snake has no segments");
  }
  return segments_.front();
}

void Snake::SetHeadPosition(Position position) {
  if (segments_.empty()) {
    segments_.push_back(position);
  } else {
    segments_.front() = position;
  }
}