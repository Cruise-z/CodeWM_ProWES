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

Snake::Snake() : current_direction_(Direction::kRight) {
  // Initialize snake with a single segment at position (0, 0)
  body_.push_back(Point(0, 0));
}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  Point head = body_.front();
  switch (direction) {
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
  
  // Insert new head at beginning of body
  body_.insert(body_.begin(), head);
  
  // Remove tail segment (unless snake is growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get the tail position
  Point tail = body_.back();
  
  // Add new segment at tail position
  body_.push_back(tail);
}

void Snake::SetPosition(const Point& position) {
  if (!body_.empty()) {
    body_.front() = position;
  }
}

Point Snake::GetHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_.front();
}

const std::vector<Point>& Snake::GetBody() const {
  return body_;
}

bool Snake::HasCollisionWithSelf() const {
  if (body_.size() < 2) {
    return false;
  }
  
  // Get head position
  Point head = body_.front();
  
  // Check if head collides with any other body segment
  // Start from index 1 to skip head itself
  for (size_t i = 1; i < body_.size(); ++i) {
    if (head.x == body_[i].x && head.y == body_[i].y) {
      return true;
    }
  }
  
  return false;
}