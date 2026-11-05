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
    : body_{{10, 10}},  // Default starting position at center
      direction_{0, 1} {  // Default direction: moving up
}

void Snake::move() {
    if (body_.empty()) {
        return;
    }
    
    // Calculate new head position based on current direction
    auto head = body_.front();
    auto new_head = std::make_pair(head.first + direction_.first, 
                                   head.second + direction_.second);
    
    // Add new head position to front
    body_.insert(body_.begin(), new_head);
    
    // Remove tail segment (last element)
    body_.pop_back();
}

void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the position of the last segment (tail)
    auto tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

std::pair<int, int> Snake::getHeadPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

int Snake::getLength() const {
    return static_cast<int>(body_.size());
}

void Snake::setDirection(std::pair<int, int> direction) {
    // Prevent 180-degree turns
    if ((direction.first != 0 && direction.first == -direction_.first) ||
        (direction.second != 0 && direction.second == -direction_.second)) {
        return;
    }
    
    direction_ = direction;
}

std::pair<int, int> Snake::getDirection() const {
    return direction_;
}

void Snake::setPosition(std::pair<int, int> position) {
    if (body_.empty()) {
        body_.push_back(position);
    } else {
        body_.front() = position;
    }
}