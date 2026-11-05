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
    : direction_(Direction::kUp) {
  body_.push_back(start_position);
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
  Position new_head = body_.front();
  switch (direction_) {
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
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get the position of the tail
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  return body_.empty() ? Position{0, 0} : body_.front();
}

size_t Snake::GetLength() const {
  return body_.size();
}

void Snake::SetPosition(int x, int y) {
  if (!body_.empty()) {
    body_.front().x = x;
    body_.front().y = y;
  }
}