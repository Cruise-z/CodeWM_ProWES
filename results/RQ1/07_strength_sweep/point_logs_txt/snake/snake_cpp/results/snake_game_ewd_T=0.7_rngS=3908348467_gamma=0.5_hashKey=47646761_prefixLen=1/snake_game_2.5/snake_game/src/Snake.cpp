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

Snake::Snake(const std::vector<Point>& initial_body) : body_(initial_body) {}

void Snake::Move(Direction direction) {
  if (body_.empty()) {
    return;
  }

  // Get the current head position
  Point head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::kUp:
      head.first -= 1;
      break;
    case Direction::kDown:
      head.first += 1;
      break;
    case Direction::kLeft:
      head.second -= 1;
      break;
    case Direction::kRight:
      head.second += 1;
      break;
  }
  
  // Add new head position to front
  body_.insert(body_.begin(), head);
  
  // Remove tail (last element) to simulate movement
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the current tail position
  Point tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
}

const std::vector<Point>& Snake::GetBody() const {
  return body_;
}