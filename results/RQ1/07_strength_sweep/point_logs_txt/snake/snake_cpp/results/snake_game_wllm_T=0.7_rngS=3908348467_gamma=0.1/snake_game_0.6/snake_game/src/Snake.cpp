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

Snake::Snake(const std::vector<int16_t>& initial_position)
    : body_({initial_position}) {}

void Snake::Move(Direction direction) {
  if (body_.empty()) {
    return;
  }

  // Get the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      head[1] -= 1;
      break;
    case Direction::DOWN:
      head[1] += 1;
      break;
    case Direction::LEFT:
      head[0] -= 1;
      break;
    case Direction::RIGHT:
      head[0] += 1;
      break;
  }
  
  // Add new head position to the front
  body_.insert(body_.begin(), head);
  
  // Remove the tail (last element)
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add a new segment at the tail position
  body_.push_back(body_.back());
}

const std::vector<int16_t>& Snake::GetPosition() const {
  if (body_.empty()) {
    static const std::vector<int16_t> empty_position = {0, 0};
    return empty_position;
  }
  return body_.front();
}

const std::vector<std::vector<int16_t>>& Snake::GetBody() const {
  return body_;
}