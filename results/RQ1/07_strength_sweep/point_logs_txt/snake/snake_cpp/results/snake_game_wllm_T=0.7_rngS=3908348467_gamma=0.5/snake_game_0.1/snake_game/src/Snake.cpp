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

const Position Snake::kDefaultPosition = {10, 10};
const Direction Snake::kDefaultDirection = Direction::kRight;

Snake::Snake()
    : body_{kDefaultPosition},
      direction_(kDefaultDirection) {}

void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Get the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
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
  
  // Insert new head position at the beginning
  body_.insert(body_.begin(), head);
  
  // Remove the tail (last element)
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the tail position (last element)
  auto tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
}

void Snake::SetPosition(const Position& position) {
  if (body_.empty()) {
    body_.push_back(position);
  } else {
    body_.front() = position;
  }
}

Position Snake::GetPosition() const {
  if (body_.empty()) {
    return kDefaultPosition;
  }
  return body_.front();
}

const std::vector<Position>& Snake::GetBody() const {
  return body_;
}

void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

Direction Snake::GetDirection() const {
  return direction_;
}