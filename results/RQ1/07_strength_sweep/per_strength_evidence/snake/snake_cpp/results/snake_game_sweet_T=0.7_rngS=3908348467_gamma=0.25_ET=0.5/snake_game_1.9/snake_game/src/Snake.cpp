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

Snake::Snake() : segments_({kDefaultPosition}), direction_(kDefaultDirection) {}

void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Get the current head position
  Position head = segments_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::kUp:
      head.y -= 1;
      break;
    case Direction::kDown:
      head.y += 1;
      break;
    case Direction::kLeft:
      head.x -= 1;
      break;
    case Direction::kRight:
      head.x += 1;
      break;
  }
  
  // Add new head position
  segments_.insert(segments_.begin(), head);
  
  // Remove tail segment (unless growing)
  segments_.pop_back();
}

void Snake::Grow() {
  if (segments_.empty()) {
    return;
  }
  
  // Get the current tail position
  Position tail = segments_.back();
  
  // Add new segment at the tail
  segments_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    return {0, 0};
  }
  return segments_.front();
}

void Snake::SetHeadPosition(const Position& pos) {
  if (segments_.empty()) {
    segments_.push_back(pos);
  } else {
    segments_.front() = pos;
  }
}

void Snake::ChangeDirection(Direction direction) {
  // Prevent 180-degree turns
  if ((direction == Direction::kUp && direction_ == Direction::kDown) ||
      (direction == Direction::kDown && direction_ == Direction::kUp) ||
      (direction == Direction::kLeft && direction_ == Direction::kRight) ||
      (direction == Direction::kRight && direction_ == Direction::kLeft)) {
    return;
  }
  
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}

size_t Snake::GetLength() const {
  return segments_.size();
}