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
    : head_position_{0, 0},
      body_segments_{},
      current_direction_(Direction::RIGHT) {
  // Initialize snake with one segment at origin
  body_segments_.push_back(head_position_);
}

void Snake::move() {
  // Save current head position for body movement
  Position old_head = head_position_;
  
  // Update head position based on direction
  switch (current_direction_) {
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
  
  // Move body segments: each segment follows the previous one
  if (!body_segments_.empty()) {
    // Shift all body segments to follow the previous segment
    for (size_t i = body_segments_.size(); i > 0; --i) {
      if (i == 1) {
        // First body segment follows head
        body_segments_[i-1] = old_head;
      } else {
        // Other body segments follow the previous body segment
        body_segments_[i-1] = body_segments_[i-2];
      }
    }
    // Update head position
    body_segments_[0] = head_position_;
  }
}

void Snake::grow() {
  // Add new segment at the tail (last body segment)
  if (!body_segments_.empty()) {
    Position tail_position = body_segments_.back();
    body_segments_.push_back(tail_position);
  } else {
    // If no body segments, add one at head position
    body_segments_.push_back(head_position_);
  }
}

void Snake::set_position(const Position& pos) {
  head_position_ = pos;
  // Ensure body segments match head position if snake is initialized
  if (body_segments_.empty()) {
    body_segments_.push_back(head_position_);
  } else {
    // Update head position in body segments
    body_segments_[0] = head_position_;
  }
}

Position Snake::get_head_position() const {
  return head_position_;
}

size_t Snake::get_length() const {
  return body_segments_.size();
}