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

Snake::Snake() : direction_(Direction::kRight) {
  // Initialize snake with a single segment at position (0, 0)
  body_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Point head = body_.front();
  switch (direction_) {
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
  
  // Insert new head position at the beginning of the body
  body_.insert(body_.begin(), head);
}

void Snake::Grow() {
  // Grow the snake by keeping the tail segment (last element)
  // This effectively increases the snake's length by one segment
  // The tail will be removed in the next move operation
  // For now, we just ensure the body vector has at least one element
  if (body_.empty()) {
    throw std::runtime_error("Cannot grow empty snake");
  }
}

void Snake::SetPosition(const Point& position) {
  // Clear existing body and set new initial position
  body_.clear();
  body_.push_back(position);
}

Point Snake::GetHeadPosition() const {
  if (body_.empty()) {
    throw std::runtime_error("Snake has no body segments");
  }
  return body_.front();
}

std::vector<Point> Snake::GetBodyPositions() const {
  return body_;
}