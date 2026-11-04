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

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a single segment at the origin (0, 0).
 */
Snake::Snake() : position_{{0, 0}} {
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by adding a new head segment in the given
 * direction and removing the tail segment.
 * 
 * @param direction The direction to move the snake
 */
void Snake::Move(Direction direction) {
    if (position_.empty()) {
        return;
    }
    
    // Get the current head position
    auto head = position_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.second += 1;
            break;
        case Direction::DOWN:
            head.second -= 1;
            break;
        case Direction::LEFT:
            head.first -= 1;
            break;
        case Direction::RIGHT:
            head.first += 1;
            break;
    }
    
    // Add new head
    position_.insert(position_.begin(), head);
    
    // Remove tail (keep snake length constant)
    position_.pop_back();
}

/**
 * @brief Increases the length of the snake by adding a new segment.
 * 
 * Adds a new segment to the end of the snake (tail position).
 */
void Snake::Grow() {
    if (position_.empty()) {
        return;
    }
    
    // Get the current tail position
    auto tail = position_.back();
    
    // Add new segment at tail position (snake grows by one segment)
    position_.push_back(tail);
}

/**
 * @brief Gets the current position of all snake segments.
 * 
 * @return A vector of pairs representing the (x, y) coordinates of each segment
 */
const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
    return position_;
}