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
  
  // Get current head position
  Point head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::UP:
      head.y -= 1;
      break;
    case Direction::DOWN:
      head.y += 1;
      break;
    case Direction::LEFT:
      head.x -= 1;
      break;
    case Direction::RIGHT:
      head.x += 1;
      break;
  }
  
  // Add new head position
  body_.insert(body_.begin(), head);
  
  // Remove tail (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Get current tail position
  Point tail = body_.back();
  
  // Add new segment at tail position
  body_.push_back(tail);
}

size_t Snake::GetLength() const {
  return body_.size();
}

Point Snake::GetHead() const {
  return body_.front();
}

std::vector<Point> Snake::GetBody() const {
  return body_;
}