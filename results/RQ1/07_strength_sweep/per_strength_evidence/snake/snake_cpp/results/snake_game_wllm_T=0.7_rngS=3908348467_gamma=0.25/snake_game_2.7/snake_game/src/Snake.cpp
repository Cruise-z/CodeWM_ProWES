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

Snake::Snake(const Point& initial_pos, uint32_t initial_length)
    : direction_(Direction::kRight) {
  if (initial_length < 1) {
    throw std::invalid_argument("Snake must have at least one segment");
  }
  
  // Initialize snake body with all segments at the same position
  for (uint32_t i = 0; i < initial_length; ++i) {
    body_.push_back(initial_pos);
  }
}

void Snake::Move() {
  if (body_.empty()) {
    return;
  }
  
  // Save the current head position for potential body segment movement
  Point old_head = body_.front();
  
  // Calculate new head position based on direction
  Point new_head = old_head;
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
  
  // Shift all body segments forward
  for (size_t i = body_.size() - 1; i > 0; --i) {
    body_[i] = body_[i - 1];
  }
  
  // Set new head position
  body_[0] = new_head;
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add new segment at the tail position
  Point tail = body_.back();
  body_.push_back(tail);
}

void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

Point Snake::GetHead() const {
  if (body_.empty()) {
    return Point{0, 0};
  }
  return body_.front();
}

uint32_t Snake::GetLength() const {
  return static_cast<uint32_t>(body_.size());
}