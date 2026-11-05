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
  body_segments_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  auto head = body_segments_[0];
  switch (direction) {
    case Direction::UP:
      head.second -= 1;
      break;
    case Direction::DOWN:
      head.second += 1;
      break;
    case Direction::LEFT:
      head.first -= 1;
      break;
    case Direction::RIGHT:
      head.first += 1;
      break;
  }
  
  // Insert new head position at the beginning of the body
  body_segments_.insert(body_segments_.begin(), head);
}

void Snake::Grow() {
  // Get the tail position (last element)
  auto tail = body_segments_.back();
  
  // Add a new segment at the tail position
  body_segments_.push_back(tail);
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (body_segments_.empty()) {
    throw std::runtime_error("Snake has no segments");
  }
  return body_segments_[0];
}

std::vector<std::pair<int, int>> Snake::GetBodySegments() const {
  return body_segments_;
}