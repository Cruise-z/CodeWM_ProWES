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
 * @param initial_position The starting position of the snake's head
 */
Snake::Snake(std::pair<int, int> initial_position) {
    body_.push_back(initial_position);
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by moving its head one step in the given
 * direction while keeping the body segments in their relative positions.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    if (body_.empty()) {
        return;
    }
    
    // Get the current head position
    auto head = body_[0];
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.first -= 1;
            break;
        case Direction::DOWN:
            head.first += 1;
            break;
        case Direction::LEFT:
            head.second -= 1;
            break;
        case Direction::RIGHT:
            head.second += 1;
            break;
    }
    
    // Shift all body segments one position forward
    for (size_t i = body_.size(); i > 0; --i) {
        if (i == 1) {
            body_[i-1] = head;
        } else {
            body_[i-1] = body_[i-2];
        }
    }
}

/**
 * @brief Makes the snake grow by adding a new segment at its tail.
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the last segment position
    auto tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The coordinates of the snake's head
 */
std::pair<int, int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_[0];
}

/**
 * @brief Gets all positions of the snake's body segments.
 * 
 * @return std::vector<std::pair<int, int>> Vector containing all body segment positions
 */
std::vector<std::pair<int, int>> Snake::get_body_positions() const {
    return body_;
}