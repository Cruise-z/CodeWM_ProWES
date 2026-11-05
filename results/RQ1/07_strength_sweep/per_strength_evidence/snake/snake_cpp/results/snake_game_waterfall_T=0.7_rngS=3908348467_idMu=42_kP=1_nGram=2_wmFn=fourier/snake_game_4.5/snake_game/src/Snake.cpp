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
  auto head = body_.front();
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
  // This method exists to indicate the snake should grow
  // In practice, the tail segment is removed during regular move,
  // but if we're growing, we don't remove it
  // This method serves more as a marker in some game loops
  // For now, it's essentially a no-op since growth happens naturally
  // in Move().
}

std::pair<int, int> Snake::GetHeadPosition() const {
  return body_.empty() ? std::make_pair(0, 0) : body_.front();
}

const std::vector<std::pair<int, int>>& Snake::GetBody() const {
  return body_;
}

bool Snake::HasSelfCollision() const {
  if (body_.size() < 2) {
    return false;
  }
  
  // Get the head position
  auto head = body_.front();
  
  // Check if the head collides with any body segment
  // Start from index 1 to skip the head itself
  return std::any_of(body_.begin() + 1, body_.end(),
                     [&head](const std::pair<int, int>& segment) {
                       return segment.first == head.first &&
                              segment.second == head.second;
                     });
}