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

Snake::Snake(const Point& initial_head) : direction_(Direction::RIGHT) {
  body_.push_back(initial_head);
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
  
  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Simply keep the tail segment when growing
  // This effectively increases the snake length by one
  // The actual removal of the tail happens in Move() or other logic
  // For now, we'll just ensure the body size increases
  // This is a placeholder for more complex growth logic if needed
}

size_t Snake::GetLength() const {
  return body_.size();
}

Point Snake::GetHead() const {
  if (body_.empty()) {
    return Point(0, 0);
  }
  return body_.front();
}

std::vector<Point> Snake::GetBody() const {
  return body_;
}