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

Snake::Snake(std::pair<int, int> start_position) : body_({start_position}) {}

void Snake::Move(int dx, int dy) {
  if (body_.empty()) {
    return;
  }

  // Store the current head position
  auto head = body_.front();

  // Calculate new head position
  std::pair<int, int> new_head(head.first + dx, head.second + dy);

  // Shift all body segments forward (remove tail, add new head)
  body_.pop_back();  // Remove the tail
  body_.insert(body_.begin(), new_head);  // Add new head at front
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }

  // Get the position of the tail
  auto tail = body_.back();

  // Add a new segment at the tail position
  body_.push_back(tail);
}

std::pair<int, int> Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

size_t Snake::GetLength() const {
  return body_.size();
}

void Snake::SetPosition(int x, int y) {
  if (!body_.empty()) {
    body_.front().first = x;
    body_.front().second = y;
  }
}