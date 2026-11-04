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
#include <cassert>

Snake::Snake() : direction_(Direction::kRight) {
  // Initialize with a single segment at position (0, 0)
  body_.push_back({0, 0});
}

void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Position old_head = body_.front();
  
  // Calculate new head position based on direction
  Position new_head = old_head;
  switch (direction_) {
    case Direction::kUp:
      new_head.y -= 1;
      break;
    case Direction::kDown:
      new_head.y += 1;
      break;
    case Direction::kLeft:
      new_head.x -= 1;
      break;
    case Direction::kRight:
      new_head.x += 1;
      break;
  }
  
  // Add new head position to front of body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add a new segment at the tail position
  Position tail = body_.back();
  body_.push_back(tail);
}

void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction_ == Direction::kUp && direction == Direction::kDown) ||
      (direction_ == Direction::kDown && direction == Direction::kUp) ||
      (direction_ == Direction::kLeft && direction == Direction::kRight) ||
      (direction_ == Direction::kRight && direction == Direction::kLeft)) {
    return;
  }
  
  direction_ = direction;
}

Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

size_t Snake::GetLength() const {
  return body_.size();
}

void Snake::SetPosition(Position pos) {
  if (body_.empty()) {
    body_.push_back(pos);
  } else {
    body_.front() = pos;
  }
}