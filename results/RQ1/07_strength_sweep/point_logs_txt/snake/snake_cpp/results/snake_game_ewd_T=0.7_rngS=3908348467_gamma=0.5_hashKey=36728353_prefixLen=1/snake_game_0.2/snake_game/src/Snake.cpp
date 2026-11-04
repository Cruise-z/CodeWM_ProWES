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

Snake::Snake() : position_({0, 0}), direction_(Direction::RIGHT) {
  // Initialize snake with default length
  segments_.push_back(position_);
}

std::pair<int, int> Snake::getPosition() const {
  return position_;
}

Direction Snake::getDirection() const {
  return direction_;
}

int Snake::getLength() const {
  return segments_.size();
}

void Snake::setPosition(const std::pair<int, int>& position) {
  position_ = position;
  // Update the head position in segments
  if (!segments_.empty()) {
    segments_[0] = position_;
  }
}

void Snake::setDirection(Direction direction) {
  direction_ = direction;
}

void Snake::move() {
  // Calculate new head position based on current direction
  std::pair<int, int> new_head = position_;
  switch (direction_) {
    case Direction::UP:
      new_head.second -= 1;
      break;
    case Direction::DOWN:
      new_head.second += 1;
      break;
    case Direction::LEFT:
      new_head.first -= 1;
      break;
    case Direction::RIGHT:
      new_head.first += 1;
      break;
  }

  // Update position
  position_ = new_head;
  
  // Add new head to segments
  segments_.insert(segments_.begin(), position_);
  
  // Remove tail segment to maintain snake length (unless growing)
  if (segments_.size() > kDefaultLength) {
    segments_.pop_back();
  }
}

void Snake::grow() {
  // Add a new segment at the tail position
  if (!segments_.empty()) {
    segments_.push_back(segments_.back());
  }
}