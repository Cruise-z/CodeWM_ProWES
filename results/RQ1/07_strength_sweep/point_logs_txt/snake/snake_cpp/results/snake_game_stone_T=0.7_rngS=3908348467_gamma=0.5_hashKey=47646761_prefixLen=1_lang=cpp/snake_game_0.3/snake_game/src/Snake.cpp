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

Snake::Snake() : body_{{10, 10}}, direction_(Direction::kRight) {
  // Initialize snake with one segment at center of map (default 20x20)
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
  
  // Insert new head at front
  body_.insert(body_.begin(), head);
  
  // Remove tail (unless growing)
  body_.pop_back();
}

void Snake::Grow() {
  // Add a new segment at the tail (keep the last segment)
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

void Snake::SetPosition(const Point& position) {
  if (!body_.empty()) {
    body_.front() = position;
  }
}

Point Snake::GetPosition() const {
  return body_.empty() ? Point{0, 0} : body_.front();
}

const std::vector<Point>& Snake::GetBody() const {
  return body_;
}

bool Snake::CheckSelfCollision() const {
  if (body_.size() < 2) {
    return false;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  const Point& head = body_.front();
  return std::any_of(body_.begin() + 1, body_.end(),
                     [&head](const Point& segment) { return segment == head; });
}