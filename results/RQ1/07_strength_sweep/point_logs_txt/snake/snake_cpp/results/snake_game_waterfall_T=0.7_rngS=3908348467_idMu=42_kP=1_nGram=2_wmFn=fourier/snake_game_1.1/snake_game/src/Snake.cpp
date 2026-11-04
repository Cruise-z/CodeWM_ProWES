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

Snake::Snake() : direction_(Direction::kRight) {
  // Initialize snake with a single segment at the center
  body_.push_back({0, 0});
}

void Snake::Move() {
  // Get the next head position based on current direction
  Position next_head = GetNextHeadPosition();
  
  // Add new head position to the front of the body
  body_.insert(body_.begin(), next_head);
  
  // Remove the last segment (tail) to simulate movement
  body_.pop_back();
}

void Snake::Grow() {
  // Get the current tail position
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  // Return the position of the first segment (head)
  return body_.front();
}

bool Snake::CheckCollision(const Map& map) const {
  // Get the current head position
  Position head = GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  for (size_t i = 1; i < body_.size(); ++i) {
    if (body_[i].x == head.x && body_[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction == Direction::kUp && direction_ != Direction::kDown) ||
      (direction == Direction::kDown && direction_ != Direction::kUp) ||
      (direction == Direction::kLeft && direction_ != Direction::kRight) ||
      (direction == Direction::kRight && direction_ != Direction::kLeft)) {
    direction_ = direction;
  }
}

Position Snake::GetNextHeadPosition() const {
  // Get current head position
  Position head = GetHeadPosition();
  
  // Calculate next head position based on direction
  switch (direction_) {
    case Direction::kUp:
      return {head.x, head.y - 1};
    case Direction::kDown:
      return {head.x, head.y + 1};
    case Direction::kLeft:
      return {head.x - 1, head.y};
    case Direction::kRight:
      return {head.x + 1, head.y};
  }
  
  // This should never happen, but just in case
  return head;
}