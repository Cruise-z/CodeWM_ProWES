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
#include <vector>

Snake::Snake()
    : direction_(Direction::RIGHT),
      position_({10, 10}),
      size_(1) {}

void Snake::move() {
  // Move the snake one step in its current direction
  switch (direction_) {
    case Direction::UP:
      position_[1] -= 1;
      break;
    case Direction::DOWN:
      position_[1] += 1;
      break;
    case Direction::LEFT:
      position_[0] -= 1;
      break;
    case Direction::RIGHT:
      position_[0] += 1;
      break;
  }
}

void Snake::grow() {
  // Make the snake grow by one segment
  size_ += 1;
}

void Snake::setDirection(Direction direction) {
  // Set the snake's current direction
  direction_ = direction;
}

Snake::Direction Snake::getDirection() const {
  // Get the snake's current direction
  return direction_;
}

std::vector<int> Snake::getPosition() const {
  // Get the snake's position
  return position_;
}

void Snake::setPosition(const std::vector<int>& position) {
  // Set the snake's position
  position_ = position;
}

int Snake::getSize() const {
  // Get the snake's size
  return size_;
}