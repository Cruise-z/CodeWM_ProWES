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
  // Initialize snake with a single segment at position (0, 0)
  body_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_.front();
  switch (direction) {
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
  
  // Insert new head position at the beginning of the body
  body_.insert(body_.begin(), new_head);
  
  // Remove the last segment (tail) to simulate movement
  body_.pop_back();
}

void Snake::Grow() {
  // Add a new segment at the end of the body (tail position)
  if (!body_.empty()) {
    Position tail = body_.back();
    body_.push_back(tail);
  }
}

Position Snake::GetHeadPosition() const {
  return body_.front();
}

size_t Snake::GetLength() const {
  return body_.size();
}

void Snake::SetPosition(const Position& position) {
  if (!body_.empty()) {
    body_.front() = position;
  }
}

bool Snake::CheckSelfCollision() const {
  if (body_.size() < 2) {
    return false;
  }
  
  Position head = body_.front();
  // Check if head collides with any other segment (excluding head itself)
  auto it = std::find_if(body_.begin() + 1, body_.end(),
                         [&head](const Position& pos) { return pos == head; });
  
  return (it != body_.end());
}