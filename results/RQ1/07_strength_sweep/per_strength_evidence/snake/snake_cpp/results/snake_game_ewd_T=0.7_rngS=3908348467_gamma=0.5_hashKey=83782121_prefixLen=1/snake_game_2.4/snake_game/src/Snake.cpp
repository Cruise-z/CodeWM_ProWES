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

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : direction_(kDefaultDirection) {
    // Initialize snake body with default length
    for (int i = 0; i < kDefaultLength; ++i) {
        body_.push_back({kDefaultHeadX - i, kDefaultHeadY});
    }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The tail segment is removed, and a new head segment is added
 * in the direction of movement.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Get the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case 0: // Up
            head.second -= 1;
            break;
        case 1: // Right
            head.first += 1;
            break;
        case 2: // Down
            head.second += 1;
            break;
        case 3: // Left
            head.first -= 1;
            break;
    }
    
    // Add new head position
    body_.insert(body_.begin(), head);
    
    // Remove tail segment
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * Called when the snake consumes food. Increases the snake's
 * length by one segment.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the position of the tail segment
    auto tail = body_.back();
    
    // Add new segment at the tail position (effectively extending the snake)
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x,y coordinates of the snake's head.
 */
std::pair<int, int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Gets the current positions of all segments of the snake.
 * 
 * @return std::vector<std::pair<int, int>> Vector of x,y coordinates
 *         representing each segment of the snake's body.
 */
std::vector<std::pair<int, int>> Snake::get_body_positions() const {
    return body_;
}