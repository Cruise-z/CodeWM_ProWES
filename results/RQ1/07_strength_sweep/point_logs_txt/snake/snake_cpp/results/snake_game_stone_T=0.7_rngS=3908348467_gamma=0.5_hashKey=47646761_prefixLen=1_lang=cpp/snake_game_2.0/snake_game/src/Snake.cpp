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

Snake::Snake() : body_({Point(10, 10)}), direction_(Direction::kRight) {
  // Initialize snake with one segment at center of map (default 20x20)
}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on current direction
  Point new_head = body_.front();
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
  
  // Insert new head at front of body
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Simply keep the tail when growing - the tail will be removed in Move
  // For simplicity, we'll just add a new segment at the tail position
  // In a real implementation, we might want to preserve the tail position
  // But for this basic implementation, we'll let the next Move() remove the tail
  // and keep the current tail as the new head
  body_.push_back(body_.back());
}

void Snake::SetPosition(const Point& position) {
  if (!body_.empty()) {
    body_.front() = position;
  }
}

Point Snake::GetPosition() const {
  return body_.empty() ? Point(0, 0) : body_.front();
}

size_t Snake::GetLength() const {
  return body_.size();
}