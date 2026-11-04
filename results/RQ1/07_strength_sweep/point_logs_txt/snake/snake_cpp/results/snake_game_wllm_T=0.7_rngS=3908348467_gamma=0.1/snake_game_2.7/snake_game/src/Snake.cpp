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

Snake::Snake() 
    : segments_({Point(10, 10)}),  // Start with one segment at center
      direction_(std::make_pair(0, 1)) {  // Initial direction: moving down
}

void Snake::move() {
  if (segments_.empty()) {
    return;
  }
  
  // Get current head position
  Point head = segments_.front();
  
  // Calculate new head position based on direction
  int new_x = head.x + direction_.first;
  int new_y = head.y + direction_.second;
  
  // Insert new head at beginning of segments
  segments_.insert(segments_.begin(), Point(new_x, new_y));
  
  // Remove tail segment (unless growing)
  segments_.pop_back();
}

void Snake::grow() {
  // If snake has no segments, initialize with one
  if (segments_.empty()) {
    segments_.push_back(Point(10, 10));
    return;
  }
  
  // Add new segment at the end (same position as last segment)
  Point tail = segments_.back();
  segments_.push_back(tail);
}

Point Snake::get_head() const {
  if (segments_.empty()) {
    throw std::runtime_error("Snake has no segments");
  }
  return segments_.front();
}

std::vector<Point> Snake::get_segments() const {
  return segments_;
}

void Snake::set_direction(int dx, int dy) {
  // Prevent 180-degree turns
  if ((dx != 0 || dy != 0) && 
      !(dx == -direction_.first && dy == -direction_.second)) {
    direction_.first = dx;
    direction_.second = dy;
  }
}

bool Snake::check_self_collision() const {
  if (segments_.size() < 2) {
    return false;
  }
  
  Point head = segments_.front();
  
  // Check if head collides with any body segment (excluding head itself)
  auto head_it = segments_.begin();
  ++head_it;  // Skip head
  return std::find(head_it, segments_.end(), head) != segments_.end();
}