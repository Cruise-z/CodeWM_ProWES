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

Snake::Snake(const std::vector<int16_t>& initial_position)
    : body_({initial_position}),
      current_direction_(Direction::UP) {}

void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on direction
  auto head = body_[0];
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
  
  // Insert new head position at the beginning
  body_.insert(body_.begin(), head);
}

void Snake::Grow() {
  // Simply add a new segment at the tail (last position)
  // This effectively increases the snake length by one
  body_.push_back(body_.back());
}

const std::vector<int16_t>& Snake::GetPosition() const {
  return body_[0];  // Return head position
}

const std::vector<std::vector<int16_t>>& Snake::GetBody() const {
  return body_;
}