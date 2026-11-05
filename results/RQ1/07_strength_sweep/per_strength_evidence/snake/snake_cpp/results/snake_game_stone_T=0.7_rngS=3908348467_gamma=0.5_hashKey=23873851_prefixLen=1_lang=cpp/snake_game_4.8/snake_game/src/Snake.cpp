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

Snake::Snake() : body_({Point(5, 5)}), direction_(0, 1) {}

void Snake::Move(const std::pair<int, int>& direction) {
  // Update direction
  direction_ = direction;
  
  // Calculate new head position
  Point new_head = body_.front();
  new_head.x += direction_.first;
  new_head.y += direction_.second;
  
  // Insert new head at beginning of body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (last element)
  body_.pop_back();
}

void Snake::Grow() {
  // Add new segment at the tail
  body_.push_back(body_.back());
}

Point Snake::GetHeadPosition() const {
  return body_.front();
}

const std::vector<Point>& Snake::GetBody() const {
  return body_;
}

bool Snake::CheckSelfCollision() const {
  // Check if head collides with any body segment
  Point head = body_.front();
  return std::any_of(body_.begin() + 1, body_.end(),
                     [&head](const Point& segment) {
                       return segment.x == head.x && segment.y == head.y;
                     });
}

void Snake::SetHeadPosition(const Point& pos) {
  if (!body_.empty()) {
    body_.front() = pos;
  }
}