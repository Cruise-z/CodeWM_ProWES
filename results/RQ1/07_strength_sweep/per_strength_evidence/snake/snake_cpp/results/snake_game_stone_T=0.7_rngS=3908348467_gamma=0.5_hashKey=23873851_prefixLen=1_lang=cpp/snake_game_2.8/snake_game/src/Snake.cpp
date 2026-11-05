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
    : position_({10, 10}),  // Default starting position
      length_(1),           // Default length
      direction_(1) {       // Default direction: right
}

void Snake::move() {
  // Update position based on direction
  switch (direction_) {
    case 0:  // Up
      position_.first--;
      break;
    case 1:  // Right
      position_.second++;
      break;
    case 2:  // Down
      position_.first++;
      break;
    case 3:  // Left
      position_.second--;
      break;
  }
}

void Snake::grow() {
  length_++;
}

void Snake::set_position(const Position& pos) {
  position_ = pos;
}

Position Snake::get_position() const {
  return position_;
}

int Snake::get_length() const {
  return length_;
}