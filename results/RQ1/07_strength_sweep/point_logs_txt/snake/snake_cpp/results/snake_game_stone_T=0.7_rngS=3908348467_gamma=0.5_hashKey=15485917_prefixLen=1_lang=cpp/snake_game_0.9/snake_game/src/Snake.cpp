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
#include <stdexcept>

Snake::Snake() : segments_{{5, 5}}, direction_(Direction::kRight) {
  // Initialize snake with one segment at center of map (5,5)
  // Default direction is right
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Point head = segments_.front();
  switch (direction_) {
    case Direction::kUp:
      head.y -= 1;
      break;
    case Direction::kDown:
      head.y += 1;
      break;
    case Direction::kLeft:
      head.x -= 1;
      break;
    case Direction::kRight:
      head.x += 1;
      break;
  }
  
  // Insert new head position at beginning of segments
  segments_.insert(segments_.begin(), head);
}

void Snake::Grow() {
  // Grow the snake by keeping the tail segment (last element)
  // This effectively increases the snake length by one
  // The actual removal of tail happens during Move() or when processing collisions
}

Point Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    throw std::runtime_error("Snake has no segments");
  }
  return segments_.front();
}

void Snake::SetPosition(const Point& position) {
  if (segments_.empty()) {
    segments_.push_back(position);
  } else {
    segments_.front() = position;
  }
}

std::vector<Point> Snake::GetSegments() const {
  return segments_;
}

bool Snake::CheckSelfCollision() const {
  if (segments_.size() < 2) {
    return false;
  }
  
  // Get head position
  Point head = segments_.front();
  
  // Check if head collides with any other segment
  // Start from index 1 to skip the head itself
  for (size_t i = 1; i < segments_.size(); ++i) {
    if (head.x == segments_[i].x && head.y == segments_[i].y) {
      return true;
    }
  }
  
  return false;
}