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
  // Initialize snake with a single segment at the center of the map
  // Default size is 1 segment
  body_.push_back(Point(10, 10));
}

void Snake::Move(Direction direction) {
  // Update the direction
  current_direction_ = direction;
  
  // Get the current head position
  Point head = body_.front();
  
  // Calculate new head position based on direction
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
  
  // Insert new head position at the beginning of the body vector
  body_.insert(body_.begin(), head);
  
  // Remove the tail segment to maintain snake length (unless it grows)
  // This is handled in the Grow() method when food is consumed
}

void Snake::Grow() {
  // When growing, we don't remove the tail segment
  // The last segment remains, effectively increasing the snake's length
  // This is handled in the Move() method which adds a new head
  // No action needed here since Move() already handles growth logic
}

void Snake::SetPosition(const Point& position) {
  if (!body_.empty()) {
    body_.front() = position;
  } else {
    body_.push_back(position);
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
  
  // Get the head position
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