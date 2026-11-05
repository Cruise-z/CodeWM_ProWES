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

Snake::Snake() : current_direction_(Direction::kRight) {
  // Initialize snake with a single segment at position (0, 0)
  body_segments_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
  if (body_segments_.empty()) {
    return;
  }

  // Store the current head position
  Point head = body_segments_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::kUp:
      head.first -= 1;
      break;
    case Direction::kDown:
      head.first += 1;
      break;
    case Direction::kLeft:
      head.second -= 1;
      break;
    case Direction::kRight:
      head.second += 1;
      break;
  }
  
  // Update direction
  current_direction_ = direction;
  
  // Insert new head position at the beginning
  body_segments_.insert(body_segments_.begin(), head);
}

void Snake::Grow() {
  if (body_segments_.empty()) {
    return;
  }
  
  // Get the tail position (last segment)
  Point tail = body_segments_.back();
  
  // Add a new segment at the tail position
  body_segments_.push_back(tail);
}

void Snake::SetPosition(const Point& position) {
  if (body_segments_.empty()) {
    body_segments_.push_back(position);
  } else {
    body_segments_[0] = position;
  }
}

Point Snake::GetHeadPosition() const {
  if (body_segments_.empty()) {
    return {0, 0};
  }
  return body_segments_.front();
}

std::vector<Point> Snake::GetBodySegments() const {
  return body_segments_;
}