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
#include <algorithm>

Snake::Snake() : current_direction_(Direction::kRight) {
  // Initialize with a single segment at position (0, 0)
  body_segments_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  Point head_position = body_segments_.front();
  switch (direction) {
    case Direction::kUp:
      head_position.second -= 1;
      break;
    case Direction::kDown:
      head_position.second += 1;
      break;
    case Direction::kLeft:
      head_position.first -= 1;
      break;
    case Direction::kRight:
      head_position.first += 1;
      break;
  }
  
  // Insert new head position at the beginning
  body_segments_.insert(body_segments_.begin(), head_position);
  
  // Remove the tail segment (unless we're growing)
  body_segments_.pop_back();
}

void Snake::Grow() {
  // Get the position of the last segment (tail)
  Point tail_position = body_segments_.back();
  
  // Add a new segment at the tail position
  body_segments_.push_back(tail_position);
}

void Snake::SetPosition(const Point& position) {
  // Clear existing segments and add the new head
  body_segments_.clear();
  body_segments_.push_back(position);
}

Point Snake::GetHeadPosition() const {
  if (body_segments_.empty()) {
    return {0, 0};  // Return default position if no segments
  }
  return body_segments_.front();
}

std::vector<Point> Snake::GetBodySegments() const {
  return body_segments_;
}