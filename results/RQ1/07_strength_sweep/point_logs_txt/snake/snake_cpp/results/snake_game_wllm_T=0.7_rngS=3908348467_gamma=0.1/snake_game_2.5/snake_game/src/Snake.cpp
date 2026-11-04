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

Snake::Snake()
    : direction_(kDefaultDirectionX, kDefaultDirectionY) {
  // Initialize snake body with default starting position and length
  for (int i = 0; i < kDefaultLength; ++i) {
    body_.push_back({kDefaultStartX - i, kDefaultStartY});
  }
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  head.first += direction_.first;
  head.second += direction_.second;
  
  // Shift all body segments forward
  for (size_t i = body_.size() - 1; i > 0; --i) {
    body_[i] = body_[i - 1];
  }
  
  // Set new head position
  body_[0] = head;
}

void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add new segment at the tail (last element)
  body_.push_back(body_.back());
}

const std::pair<int, int>& Snake::get_head_position() const {
  if (body_.empty()) {
    static const std::pair<int, int> empty_pos(0, 0);
    return empty_pos;
  }
  return body_.front();
}

const std::vector<std::pair<int, int>>& Snake::get_body_positions() const {
  return body_;
}

void Snake::set_direction(int dx, int dy) {
  // Prevent 180-degree turns
  if ((dx != 0 && direction_.first == 0) || 
      (dy != 0 && direction_.second == 0)) {
    direction_ = {dx, dy};
  }
}