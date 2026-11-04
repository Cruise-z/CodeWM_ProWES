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

Snake::Snake() : body_({Position(0, 0)}), direction_(Direction::kRight) {}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position based on direction
  Position new_head = body_.front();
  switch (direction) {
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
  
  // Add new head position to front of body
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Add a new segment at the tail (last element)
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

Position Snake::GetPosition() const {
  if (body_.empty()) {
    return Position(0, 0);
  }
  return body_.front();
}

std::vector<Position> Snake::GetBody() const {
  return body_;
}