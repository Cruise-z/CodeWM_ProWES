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

Snake::Snake() : body_({{0, 0}}), current_direction_(Direction::kRight) {}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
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
  
  // Insert new head position at beginning of body
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Add a new segment at the tail (last position in body)
  // This effectively increases the snake length by one
  body_.push_back(body_.back());
}

Position Snake::GetHeadPosition() const {
  return body_.front();
}

const std::vector<Position>& Snake::GetBody() const {
  return body_;
}

bool Snake::CheckSelfCollision() const {
  // Check if the head collides with any body segment (excluding head itself)
  Position head = body_.front();
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body_.size(); ++i) {
    if (head == body_[i]) {
      return true;
    }
  }
  return false;
}