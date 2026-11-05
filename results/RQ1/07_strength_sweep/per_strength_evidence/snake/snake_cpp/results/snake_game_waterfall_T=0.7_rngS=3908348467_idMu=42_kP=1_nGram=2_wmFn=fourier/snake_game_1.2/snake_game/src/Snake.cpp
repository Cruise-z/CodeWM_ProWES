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

Snake::Snake()
    : position_({0, 0}),
      length_(1),
      direction_(Direction::kRight) {}

void Snake::Move() {
  // Update position based on current direction
  switch (direction_) {
    case Direction::kUp:
      position_[1] -= 1;
      break;
    case Direction::kDown:
      position_[1] += 1;
      break;
    case Direction::kLeft:
      position_[0] -= 1;
      break;
    case Direction::kRight:
      position_[0] += 1;
      break;
  }
}

void Snake::Grow() {
  // Increase snake length
  length_ += 1;
}

int Snake::GetLength() const {
  return length_;
}

void Snake::SetPosition(const std::vector<int>& position) {
  if (position.size() != 2) {
    throw std::invalid_argument("Position must have exactly 2 elements");
  }
  position_ = position;
}

std::vector<int> Snake::GetPosition() const {
  return position_;
}