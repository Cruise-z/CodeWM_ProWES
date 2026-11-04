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

Snake::Snake(const Position& start_position, int initial_length)
    : head_(start_position),
      direction_(Direction::kRight),
      length_(initial_length) {
  // Initialize the snake body with the starting position
  body_.reserve(initial_length);
  for (int i = 0; i < initial_length; ++i) {
    body_.push_back({start_position.x - i, start_position.y});
  }
}

void Snake::Move() {
  // Save current head position for body movement
  Position old_head = head_;
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::kUp:
      head_.y -= 1;
      break;
    case Direction::kDown:
      head_.y += 1;
      break;
    case Direction::kLeft:
      head_.x -= 1;
      break;
    case Direction::kRight:
      head_.x += 1;
      break;
  }
  
  // Move body segments
  // Shift all body segments one position forward
  for (size_t i = body_.size() - 1; i > 0; --i) {
    body_[i] = body_[i - 1];
  }
  
  // Update head position
  body_[0] = head_;
}

void Snake::Grow() {
  // Add new segment at the tail
  if (!body_.empty()) {
    Position tail = body_.back();
    body_.push_back(tail);
    length_++;
  }
}

Position Snake::GetHead() const {
  return head_;
}

int Snake::GetLength() const {
  return length_;
}

void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction == Direction::kUp && direction_ != Direction::kDown) ||
      (direction == Direction::kDown && direction_ != Direction::kUp) ||
      (direction == Direction::kLeft && direction_ != Direction::kRight) ||
      (direction == Direction::kRight && direction_ != Direction::kLeft)) {
    direction_ = direction;
  }
}