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
  Point head = body_.front();
  switch (direction) {
    case Direction::kUp:
      head.second -= 1;
      break;
    case Direction::kDown:
      head.second += 1;
      break;
    case Direction::kLeft:
      head.first -= 1;
      break;
    case Direction::kRight:
      head.first += 1;
      break;
  }
  
  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), head);
  
  // Remove the tail (last segment) to simulate movement
  body_.pop_back();
}

void Snake::Grow() {
  // Add a new segment at the tail position
  if (!body_.empty()) {
    Point tail = body_.back();
    body_.push_back(tail);
  }
}

void Snake::SetPosition(const Point& position) {
  if (!body_.empty()) {
    body_.front() = position;
  }
}

Point Snake::GetPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

const std::vector<Point>& Snake::GetBody() const {
  return body_;
}

bool Snake::CheckSelfCollision() const {
  if (body_.size() < 2) {
    return false;
  }
  
  // Get the head position
  Point head = body_.front();
  
  // Check if head collides with any other body segment
  for (size_t i = 1; i < body_.size(); ++i) {
    if (head == body_[i]) {
      return true;
    }
  }
  
  return false;
}