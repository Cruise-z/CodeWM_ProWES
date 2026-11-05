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

namespace snake_game {

Snake::Snake() : direction_(1) {  // Start moving to the right
  body_.push_back(kDefaultPosition);
}

void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Position new_head = body_.front();

  // Update head position based on direction
  switch (direction_) {
    case 0:  // Up
      new_head.second -= 1;
      break;
    case 1:  // Right
      new_head.first += 1;
      break;
    case 2:  // Down
      new_head.second += 1;
      break;
    case 3:  // Left
      new_head.first -= 1;
      break;
  }

  // Add new head position
  body_.insert(body_.begin(), new_head);

  // Remove tail (unless we're growing)
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }

  // Add a new segment at the tail
  body_.push_back(body_.back());
}

Snake::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

Snake::Body Snake::GetBody() const {
  return body_;
}

void Snake::SetHeadPosition(const Position& position) {
  if (body_.empty()) {
    body_.push_back(position);
  } else {
    body_.front() = position;
  }
}

}  // namespace snake_game