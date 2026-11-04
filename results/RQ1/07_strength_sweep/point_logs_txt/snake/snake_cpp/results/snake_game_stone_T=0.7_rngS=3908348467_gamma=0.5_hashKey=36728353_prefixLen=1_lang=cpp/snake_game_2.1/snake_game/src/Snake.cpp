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
    : position_{10, 10},  // Default starting position
      body_{10, 10},      // Initial body segment at starting position
      length_(1),         // Snake starts with length 1
      direction_(1) {     // Start moving right
}

void Snake::move() {
    // Update position based on current direction
    switch (direction_) {
        case 0:  // Up
            position_.second -= 1;
            break;
        case 1:  // Right
            position_.first += 1;
            break;
        case 2:  // Down
            position_.second += 1;
            break;
        case 3:  // Left
            position_.first -= 1;
            break;
        default:
            throw std::invalid_argument("Invalid snake direction");
    }
    
    // Add new head position to body
    body_.insert(body_.begin(), position_);
    
    // Remove tail segment to maintain length (unless growing)
    if (body_.size() > static_cast<size_t>(length_)) {
        body_.pop_back();
    }
}

void Snake::grow() {
    // Increase length
    ++length_;
    
    // Add new segment at tail position
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}

std::pair<int, int> Snake::getPosition() const {
    return position_;
}

void Snake::setPosition(const std::pair<int, int>& position) {
    position_ = position;
    // Update body to reflect new head position
    body_.clear();
    body_.push_back(position_);
}

int Snake::getLength() const {
    return length_;
}

std::vector<std::pair<int, int>> Snake::getBody() const {
    return body_;
}