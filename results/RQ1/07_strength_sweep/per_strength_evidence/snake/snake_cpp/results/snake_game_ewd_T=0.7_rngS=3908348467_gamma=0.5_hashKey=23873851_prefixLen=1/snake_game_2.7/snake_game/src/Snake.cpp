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
#include <cassert>

namespace snake_game {

Snake::Snake(const std::vector<Position>& initial_body,
             const Position& direction)
    : body_(initial_body), direction_(direction) {
  // Ensure the snake has at least one segment
  assert(!body_.empty());
}

void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Calculate new head position based on current direction
  Position new_head = body_.front();
  new_head.first += direction_.first;
  new_head.second += direction_.second;

  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
  // Simply keep the last segment to grow the snake
  // In a real implementation, you might want to add a new segment
  // at the tail, but for now we'll just preserve the current state
  // which effectively makes the snake longer by not removing the tail
}

const std::vector<Position>& Snake::GetBody() const {
  return body_;
}

const Position& Snake::GetDirection() const {
  return direction_;
}

void Snake::SetDirection(const Position& new_direction) {
  if (IsValidDirection(new_direction)) {
    direction_ = new_direction;
  }
}

bool Snake::IsValidDirection(const Position& new_direction) const {
  // Prevent 180-degree turns
  return (new_direction.first != -direction_.first ||
          new_direction.second != -direction_.second);
}

}  // namespace snake_game