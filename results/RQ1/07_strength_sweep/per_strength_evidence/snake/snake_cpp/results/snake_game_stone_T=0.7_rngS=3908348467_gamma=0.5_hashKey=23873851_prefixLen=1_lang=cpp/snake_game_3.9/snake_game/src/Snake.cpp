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

Snake::Snake()
    : body_(kDefaultLength, kDefaultPosition),
      direction_(kDefaultDirection) {
  // Initialize the snake body with default length and position
  for (size_t i = 0; i < kDefaultLength; ++i) {
    body_[i] = {kDefaultPosition.x - static_cast<int>(i), kDefaultPosition.y};
  }
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Point old_head = body_.front();

  // Calculate new head position based on direction
  Point new_head = {old_head.x + direction_.x, old_head.y + direction_.y};

  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);

  // Remove the last segment (tail) to simulate movement
  body_.pop_back();
}

void Snake::grow() {
  if (body_.empty()) {
    return;
  }

  // Get the position of the last segment (tail)
  Point tail = body_.back();

  // Add a new segment at the tail position
  body_.push_back(tail);
}

void Snake::set_position(const Point& pos) {
  if (body_.empty()) {
    return;
  }
  
  // Update the head position
  body_[0] = pos;
}

Point Snake::get_head_position() const {
  if (body_.empty()) {
    return Point(0, 0);
  }
  
  return body_.front();
}

size_t Snake::get_length() const {
  return body_.size();
}

const std::vector<Point>& Snake::get_body() const {
  return body_;
}

void Snake::set_direction(const Point& dir) {
  // Prevent 180-degree turns
  if ((dir.x != 0 && direction_.x == 0) || (dir.y != 0 && direction_.y == 0)) {
    direction_ = dir;
  }
}

Point Snake::get_direction() const {
  return direction_;
}