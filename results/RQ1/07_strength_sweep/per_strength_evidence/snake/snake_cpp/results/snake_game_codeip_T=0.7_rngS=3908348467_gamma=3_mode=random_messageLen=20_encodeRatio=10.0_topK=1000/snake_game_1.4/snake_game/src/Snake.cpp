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

Snake::Snake() : segments_{{0, 0}}, direction_{0, 1} {
  // Initialize snake with one segment at origin and moving right
}

void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Save the current head position
  Point new_head = segments_.front();
  
  // Calculate new head position based on direction
  new_head.x += direction_.x;
  new_head.y += direction_.y;
  
  // Insert new head at the beginning
  segments_.insert(segments_.begin(), new_head);
  
  // Remove the tail (last segment)
  segments_.pop_back();
}

void Snake::Grow() {
  if (segments_.empty()) {
    return;
  }
  
  // Get the position of the last segment (tail)
  Point tail = segments_.back();
  
  // Add new segment at the tail position
  segments_.push_back(tail);
}

Point Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    return Point(0, 0);
  }
  return segments_.front();
}

unsigned int Snake::GetSize() const {
  return static_cast<unsigned int>(segments_.size());
}

void Snake::SetPosition(const Point& position) {
  if (!segments_.empty()) {
    segments_.front() = position;
  }
}

bool Snake::IsSelfCollision() const {
  if (segments_.size() < 2) {
    return false;
  }
  
  Point head = segments_.front();
  
  // Check if head collides with any body segment (excluding the head itself)
  auto it = std::find_if(segments_.begin() + 1, segments_.end(),
                         [&head](const Point& p) { return p.x == head.x && p.y == head.y; });
  
  return it != segments_.end();
}