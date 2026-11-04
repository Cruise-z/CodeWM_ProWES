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

Snake::Snake(const Position& start_position, int initial_length)
    : direction_(Direction::kRight) {
  if (initial_length <= 0) {
    throw std::invalid_argument("Initial snake length must be positive");
  }
  
  // Initialize snake body with all segments at the start position
  for (int i = 0; i < initial_length; ++i) {
    body_.push_back(Position(start_position.x - i, start_position.y));
  }
}

void Snake::Move() {
  if (body_.empty()) {
    return;
  }
  
  // Save the current head position
  Position old_head = body_.front();
  
  // Calculate new head position based on direction
  Position new_head = old_head;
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
  body_.front() = new_head;
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add new segment at the tail (last segment)
  Position tail = body_.back();
  body_.push_back(tail);
}

Position Snake::GetHead() const {
  if (body_.empty()) {
    return Position(0, 0);
  }
  return body_.front();
}

int Snake::GetLength() const {
  return static_cast<int>(body_.size());
}

void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction_ == Direction::kUp && direction == Direction::kDown) ||
      (direction_ == Direction::kDown && direction == Direction::kUp) ||
      (direction_ == Direction::kLeft && direction == Direction::kRight) ||
      (direction_ == Direction::kRight && direction == Direction::kLeft)) {
    return;
  }
  
  direction_ = direction;
}