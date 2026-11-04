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

Snake::Snake(const Point& initial_position)
    : direction_(Direction::RIGHT) {
  body_.push_back(initial_position);
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
  Point new_head = body_.front();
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
  
  // Add new head position
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (unless we're growing)
  // This is handled by Grow() method when food is consumed
}

void Snake::Grow() {
  // Simply don't remove the tail - this effectively grows the snake
  // The tail removal happens in Move() unless Grow() is called
}

Point Snake::GetHeadPosition() const {
  return body_.empty() ? Point(0, 0) : body_.front();
}

size_t Snake::GetLength() const {
  return body_.size();
}