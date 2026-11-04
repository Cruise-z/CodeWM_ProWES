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

Snake::Snake() : direction_(Direction::RIGHT) {
  // Initialize snake with one segment at position (0, 0)
  body_.push_back(Position(0, 0));
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save current head position
  Position head = body_.front();

  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::UP:
      head.y--;
      break;
    case Direction::DOWN:
      head.y++;
      break;
    case Direction::LEFT:
      head.x--;
      break;
    case Direction::RIGHT:
      head.x++;
      break;
  }

  // Insert new head position at the beginning of the body
  body_.insert(body_.begin(), head);

  // Remove tail segment (last element)
  body_.pop_back();
}

void Snake::grow() {
  if (body_.empty()) {
    return;
  }

  // Get the position of the last segment (tail)
  Position tail = body_.back();

  // Add new segment at the tail position
  body_.push_back(tail);
}

void Snake::setDirection(Direction direction) {
  direction_ = direction;
}

Direction Snake::getDirection() const {
  return direction_;
}

Position Snake::getHeadPosition() const {
  if (body_.empty()) {
    return Position(0, 0);
  }
  return body_.front();
}

size_t Snake::getLength() const {
  return body_.size();
}

void Snake::setPosition(const Position& position) {
  if (!body_.empty()) {
    body_.front() = position;
  } else {
    body_.push_back(position);
  }
}