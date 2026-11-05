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
#include <stdexcept>

Snake::Snake()
    : body_{{10, 10}},  // Default starting position at center
      direction_(Direction::kRight) {
  // Initialize with a single segment at the center of the map
}

void Snake::Move() {
  if (body_.empty()) {
    return;  // Nothing to move
  }

  // Get the current head position
  Point head = body_.front();

  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::kUp:
      head.first -= 1;
      break;
    case Direction::kDown:
      head.first += 1;
      break;
    case Direction::kLeft:
      head.second -= 1;
      break;
    case Direction::kRight:
      head.second += 1;
      break;
  }

  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), head);
  
  // Remove the tail segment (last element) to simulate movement
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;  // Can't grow an empty snake
  }
  
  // Get the position of the tail (last segment)
  Point tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

void Snake::SetPosition(const Point& position) {
  if (body_.empty()) {
    body_.push_back(position);
  } else {
    body_.front() = position;
  }
}

Point Snake::GetPosition() const {
  if (body_.empty()) {
    return {0, 0};  // Return default position if snake is empty
  }
  return body_.front();  // Return head position
}

std::vector<Point> Snake::GetBody() const {
  return body_;  // Return a copy of the body segments
}

void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}