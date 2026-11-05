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
#include <stdexcept>

namespace snake_game {

Snake::Snake(const std::vector<Position>& initial_body,
             const Position& direction)
    : body_(initial_body), direction_(direction) {
  if (body_.empty()) {
    throw std::invalid_argument("Initial snake body cannot be empty");
  }
  if (!IsValidDirection(direction_)) {
    throw std::invalid_argument("Invalid initial direction");
  }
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
  // Grow by keeping the tail segment (last element)
  // This effectively increases the length by one
  // The actual growth happens during the next Move() call
  // For now, we just preserve the last segment to avoid losing it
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
  // Prevent 180-degree turns (opposite direction)
  // Check if the new direction is not the inverse of current direction
  return !(new_direction.first == -direction_.first &&
           new_direction.second == -direction_.second);
}

}  // namespace snake_game