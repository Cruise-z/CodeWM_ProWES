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
#include <utility>

Snake::Snake()
    : head_position_({0, 0}),
      length_(1),
      current_direction_(Direction::RIGHT) {
}

void Snake::move(Direction direction) {
  current_direction_ = direction;
  
  switch (direction) {
    case Direction::UP:
      head_position_.second--;
      break;
    case Direction::DOWN:
      head_position_.second++;
      break;
    case Direction::LEFT:
      head_position_.first--;
      break;
    case Direction::RIGHT:
      head_position_.first++;
      break;
  }
}

void Snake::grow() {
  length_++;
}

std::pair<int, int> Snake::get_head_position() const {
  return head_position_;
}

int Snake::get_length() const {
  return length_;
}

void Snake::set_position(std::pair<int, int> position) {
  head_position_ = position;
}