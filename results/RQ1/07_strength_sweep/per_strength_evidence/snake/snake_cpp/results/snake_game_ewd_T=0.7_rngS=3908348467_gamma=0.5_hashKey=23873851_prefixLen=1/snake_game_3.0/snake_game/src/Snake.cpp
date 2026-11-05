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

Snake::Snake() : direction_(1), body_() {
  // Initialize snake with default starting position and length
  body_.reserve(kInitialLength);
  body_.push_back({10, 10});  // Head at center
  body_.push_back({10, 9});   // Body segment
  body_.push_back({10, 8});   // Body segment
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save current head position
  Position new_head = body_.front();

  // Update head position based on direction
  switch (direction_) {
    case 1:  // Up
      new_head.second++;
      break;
    case -1: // Down
      new_head.second--;
      break;
    case 2:  // Right
      new_head.first++;
      break;
    case -2: // Left
      new_head.first--;
      break;
  }

  // Add new head position to front
  body_.insert(body_.begin(), new_head);

  // Remove tail (last element)
  body_.pop_back();
}

void Snake::grow() {
  if (body_.empty()) {
    return;
  }

  // Add new segment at tail position
  Position tail = body_.back();
  body_.push_back(tail);
}

void Snake::set_position(const Position& position) {
  if (!body_.empty()) {
    body_.front() = position;
  }
}

Position Snake::get_position() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

size_t Snake::get_length() const {
  return body_.size();
}

const std::vector<Position>& Snake::get_body() const {
  return body_;
}