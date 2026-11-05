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

Snake::Snake(const std::vector<int32_t>& initial_position)
    : body_({initial_position}), direction_(Direction::RIGHT) {
  if (initial_position.size() != 2) {
    throw std::invalid_argument("Initial position must contain exactly 2 coordinates");
  }
}

void Snake::Move(Direction direction) {
  direction_ = direction;
  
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
  
  // Add new head position to the front of the body
  body_.insert(body_.begin(), head);
  
  // Remove the tail (last element) to maintain snake length
  body_.pop_back();
}

void Snake::Grow() {
  // Get the current tail position
  auto tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

const std::vector<int32_t>& Snake::GetPosition() const {
  return body_.front();  // Return the head position
}

int32_t Snake::GetLength() const {
  return static_cast<int32_t>(body_.size());
}