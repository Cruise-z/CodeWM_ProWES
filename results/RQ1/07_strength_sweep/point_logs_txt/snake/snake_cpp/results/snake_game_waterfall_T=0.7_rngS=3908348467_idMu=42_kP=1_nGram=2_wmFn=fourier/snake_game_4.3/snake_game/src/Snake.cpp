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
    : direction_(Direction::kUp) {
  body_.push_back(start_position);
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position
  auto current_head = body_.front();
  auto new_head = CalculateNextHeadPosition(current_head, direction_);
  
  // Add new head position
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get the tail position
  auto tail = body_.back();
  
  // Add a new segment at the tail
  body_.push_back(tail);
}

std::pair<int, int> Snake::GetHeadPosition() const {
  return body_.front();
}

const std::vector<std::pair<int, int>>& Snake::GetBody() const {
  return body_;
}

bool Snake::HasSelfCollision() const {
  // Get the head position
  auto head = body_.front();
  
  // Check if head collides with any body segment (excluding the head itself)
  return std::any_of(body_.begin() + 1, body_.end(),
                     [&head](const std::pair<int, int>& segment) {
                       return segment == head;
                     });
}

std::pair<int, int> Snake::CalculateNextHeadPosition(
    const std::pair<int, int>& current_head,
    Direction direction) const {
  switch (direction) {
    case Direction::kUp:
      return {current_head.first, current_head.second + 1};
    case Direction::kDown:
      return {current_head.first, current_head.second - 1};
    case Direction::kLeft:
      return {current_head.first - 1, current_head.second};
    case Direction::kRight:
      return {current_head.first + 1, current_head.second};
  }
}