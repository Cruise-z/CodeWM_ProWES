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
  // Initialize snake with default positions
  positions_.reserve(kInitialSize);
  positions_.push_back(Position(1, 1));  // Head
  positions_.push_back(Position(0, 1));  // Body segment
  positions_.push_back(Position(0, 0));  // Tail
}

void Snake::Move() {
  if (positions_.empty()) {
    return;
  }

  // Save current head position
  Position old_head = positions_.front();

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

  // Insert new head at front
  positions_.insert(positions_.begin(), new_head);

  // Remove tail (last element)
  positions_.pop_back();
}

void Snake::Grow() {
  if (positions_.empty()) {
    return;
  }

  // Add new segment at the tail position
  Position tail = positions_.back();
  positions_.push_back(tail);
}

void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}

void Snake::SetPosition(const Position& position) {
  if (!positions_.empty()) {
    positions_.front().x = position.x;
    positions_.front().y = position.y;
  }
}

Position Snake::GetHeadPosition() const {
  if (positions_.empty()) {
    return Position(0, 0);
  }
  return positions_.front();
}

const std::vector<Position>& Snake::GetPositions() const {
  return positions_;
}