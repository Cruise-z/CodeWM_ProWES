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

Snake::Snake() : body_({{0, 0}}), direction_(Direction::kRight) {}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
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
  
  // Add new head position to front of body
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Simply add a new segment at the tail (same position as last segment)
  // This effectively increases the snake's length by one
  body_.push_back(body_.back());
}

Position Snake::GetHeadPosition() const {
  return body_.front();
}

const std::vector<Position>& Snake::GetBody() const {
  return body_;
}

bool Snake::CheckSelfCollision() const {
  // Check if head collides with any body segment (excluding head itself)
  Position head = body_.front();
  // Skip the first element (head) when comparing
  auto body_segments = body_.begin() + 1;
  return std::find(body_segments, body_.end(), head) != body_.end();
}