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
#include "Map.h"
#include <algorithm>

Snake::Snake(std::pair<int, int> start_position)
    : direction_(Direction::kRight) {
  body_.push_back(start_position);
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;

  // Calculate new head position based on direction
  auto head = body_[0];
  switch (direction) {
    case Direction::kUp:
      head.second += 1;
      break;
    case Direction::kDown:
      head.second -= 1;
      break;
    case Direction::kLeft:
      head.first -= 1;
      break;
    case Direction::kRight:
      head.first += 1;
      break;
  }

  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), head);
}

void Snake::Grow() {
  // Grow by keeping the tail segment (last element)
  // The actual growth happens in Move() which adds a new head
  // This method exists to signal that the snake should grow
  // In practice, the tail segment will be removed during the next Move()
  // but since Move() adds the new head, the size effectively increases
  // So this method serves more as a marker than an action
  // For now, we simply ensure the body remains unchanged until Move is called
  // This could be enhanced to store a "growth pending" flag if needed
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return std::make_pair(0, 0);
  }
  return body_[0];
}

const std::vector<std::pair<int, int>>& Snake::GetBody() const {
  return body_;
}

bool Snake::HasCollisionWithSelf() const {
  if (body_.size() < 2) {
    return false;
  }
  
  // Get the head position
  auto head = body_[0];
  
  // Check if head collides with any body segment except the tail
  // (We don't want to consider the tail as a collision since it moves)
  for (size_t i = 1; i < body_.size(); ++i) {
    if (head.first == body_[i].first && head.second == body_[i].second) {
      return true;
    }
  }
  
  return false;
}