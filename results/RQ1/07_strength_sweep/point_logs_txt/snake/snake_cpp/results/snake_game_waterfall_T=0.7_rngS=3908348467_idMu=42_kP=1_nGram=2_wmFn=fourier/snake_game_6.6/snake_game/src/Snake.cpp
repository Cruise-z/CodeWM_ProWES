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

Snake::Snake(const Position& start_position)
    : direction_(Direction::kRight) {
  segments_.push_back(start_position);
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
  Position new_head = segments_.front();
  switch (direction) {
    case Direction::kUp:
      new_head.y--;
      break;
    case Direction::kDown:
      new_head.y++;
      break;
    case Direction::kLeft:
      new_head.x--;
      break;
    case Direction::kRight:
      new_head.x++;
      break;
  }
  
  // Add new head position
  segments_.insert(segments_.begin(), new_head);
  
  // Remove tail segment (unless snake is growing)
  // This is handled separately in Grow()
}

void Snake::Grow() {
  // When snake grows, we don't remove the tail segment
  // So we simply leave the last segment in place
  // This effectively increases the snake length by 1
  // No action needed here as Move() already handles the growth logic
  // This method exists for explicit growth signaling
}

Position Snake::GetHeadPosition() const {
  return segments_.empty() ? Position{0, 0} : segments_.front();
}

size_t Snake::GetLength() const {
  return segments_.size();
}

void Snake::SetPosition(int x, int y) {
  if (!segments_.empty()) {
    segments_.front().x = x;
    segments_.front().y = y;
  }
}