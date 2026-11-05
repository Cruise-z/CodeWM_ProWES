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
  // Initialize snake with a single segment at the center of the map
  body_.push_back(Position(0, 0));
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_.front();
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
  
  // Insert new head position at the beginning of the body vector
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Add a new segment at the tail position (last element)
  if (!body_.empty()) {
    Position tail = body_.back();
    body_.push_back(tail);
  }
}

Position Snake::GetHeadPosition() const {
  // Return the position of the snake's head (first element)
  return body_.empty() ? Position(0, 0) : body_.front();
}

std::vector<Position> Snake::GetBodyPositions() const {
  // Return a copy of all body positions
  return body_;
}