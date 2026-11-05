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

Snake::Snake() : direction_(1, 0) {  // Start moving right by default
    // Initialize with a simple body (3 segments in a line)
    segments_.push_back({10, 10});  // Head
    segments_.push_back({9, 10});   // Body segment
    segments_.push_back({8, 10});   // Tail
}

void Snake::move() {
    if (segments_.empty()) return;
    
    // Save the current head position
    auto head = segments_.front();
    
    // Calculate new head position based on direction
    auto new_head = std::make_pair(head.first + direction_.first, 
                                   head.second + direction_.second);
    
    // Insert new head at the beginning
    segments_.insert(segments_.begin(), new_head);
    
    // Remove the tail (last segment)
    segments_.pop_back();
}

void Snake::grow() {
    if (segments_.empty()) return;
    
    // Get the position of the last segment (tail)
    auto tail = segments_.back();
    
    // Add a new segment at the tail position
    segments_.push_back(tail);
}

void Snake::setDirection(const std::pair<int, int>& new_direction) {
    // Prevent 180-degree turns (can't reverse direction directly)
    if ((new_direction.first != -direction_.first) || 
        (new_direction.second != -direction_.second)) {
        direction_ = new_direction;
    }
}

std::pair<int, int> Snake::getDirection() const {
    return direction_;
}

std::pair<int, int> Snake::getHeadPosition() const {
    if (segments_.empty()) {
        return {0, 0};  // Default position if empty
    }
    return segments_.front();
}

std::vector<std::pair<int, int>> Snake::getSegments() const {
    return segments_;
}

bool Snake::checkSelfCollision() const {
    if (segments_.size() < 2) return false;
    
    auto head = segments_.front();
    
    // Check if head collides with any body segment (excluding head itself)
    for (size_t i = 1; i < segments_.size(); ++i) {
        if (segments_[i] == head) {
            return true;
        }
    }
    
    return false;
}

void Snake::reset() {
    segments_.clear();
    
    // Reinitialize with default segments
    segments_.push_back({10, 10});  // Head
    segments_.push_back({9, 10});   // Body segment
    segments_.push_back({8, 10});   // Tail
    
    // Reset direction to right
    direction_ = {1, 0};
}