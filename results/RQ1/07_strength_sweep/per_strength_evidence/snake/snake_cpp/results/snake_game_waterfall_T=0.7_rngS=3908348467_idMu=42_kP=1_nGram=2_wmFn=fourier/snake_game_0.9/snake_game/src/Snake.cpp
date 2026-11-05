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
  // Initialize snake with a single segment at the origin
  body_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_.front();
  switch (direction_) {
    case Direction::UP:
      new_head.y -= 1;
      break;
    case Direction::DOWN:
      new_head.y += 1;
      break;
    case Direction::LEFT:
      new_head.x -= 1;
      break;
    case Direction::RIGHT:
      new_head.x += 1;
      break;
  }
  
  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail segment (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get the position of the tail segment
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  return body_.front();
}

std::vector<Position> Snake::GetBody() const {
  return body_;
}