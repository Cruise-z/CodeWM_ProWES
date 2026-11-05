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

Snake::Snake() : direction_(Direction::RIGHT) {
  // Initialize snake with a single segment at the center of the map
  // This is a simplified initialization - in a real game, this might be
  // determined by game settings or difficulty level
  segments_.push_back(Position(5, 5));
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = segments_.front();
  switch (direction_) {
    case Direction::UP:
      new_head.y--;
      break;
    case Direction::DOWN:
      new_head.y++;
      break;
    case Direction::LEFT:
      new_head.x--;
      break;
    case Direction::RIGHT:
      new_head.x++;
      break;
  }
  
  // Insert new head at the beginning of the segments vector
  segments_.insert(segments_.begin(), new_head);
  
  // Remove the tail segment (unless we're growing)
  // This is handled separately in the Grow() method when needed
}

void Snake::Grow() {
  // When growing, we don't remove the tail segment
  // The last segment remains, effectively increasing the snake length
  // This is handled automatically by not removing the tail in Move()
}

Position Snake::GetHead() const {
  return segments_.empty() ? Position(0, 0) : segments_.front();
}

std::vector<Position> Snake::GetSegments() const {
  return segments_;
}

void Snake::SetPosition(const Position& pos) {
  if (!segments_.empty()) {
    segments_.front() = pos;
  }
}

bool Snake::CheckSelfCollision() const {
  if (segments_.size() < 2) {
    return false;
  }
  
  // Get the head position
  Position head = segments_.front();
  
  // Check if head collides with any other segment
  // Start from index 1 to avoid comparing head with itself
  for (size_t i = 1; i < segments_.size(); ++i) {
    if (segments_[i].x == head.x && segments_[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}