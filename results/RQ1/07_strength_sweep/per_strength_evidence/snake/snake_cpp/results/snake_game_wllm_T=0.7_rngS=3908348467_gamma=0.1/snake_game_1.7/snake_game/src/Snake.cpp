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

Snake::Snake(std::pair<int, int> initial_position)
    : body_{initial_position}, direction_(Direction::RIGHT) {}

void Snake::Move(Direction direction) {
  // Update direction
  direction_ = direction;
  
  // Get the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      head.second -= 1;
      break;
    case Direction::DOWN:
      head.second += 1;
      break;
    case Direction::LEFT:
      head.first -= 1;
      break;
    case Direction::RIGHT:
      head.first += 1;
      break;
  }
  
  // Add new head position to front of body
  body_.insert(body_.begin(), head);
}

void Snake::Grow() {
  // Simply add another segment at the tail (no change in tail position)
  // This effectively increases the snake length by one
  body_.push_back(body_.back());
}

const std::vector<std::pair<int, int>>& Snake::GetBody() const {
  return body_;
}