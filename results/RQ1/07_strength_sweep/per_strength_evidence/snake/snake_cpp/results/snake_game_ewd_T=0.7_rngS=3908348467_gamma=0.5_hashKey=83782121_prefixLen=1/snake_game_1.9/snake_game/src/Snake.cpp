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
 * @brief Constructs a new Snake instance with default initial state.
 * 
 * Creates a snake with an initial position and length. The default
 * initial position is at (5, 5) with a length of 3 segments.
 */
Snake::Snake()
    : direction_(Direction::RIGHT) {
    // Initialize with a default body consisting of 3 segments
    // positioned horizontally starting at (5, 5)
    body_.push_back({5, 5});   // Head
    body_.push_back({4, 5});   // Segment 1
    body_.push_back({3, 5});   // Segment 2
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by moving it one grid cell in the
 * direction it is currently facing.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Get the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case Direction::UP:
            head.second--;  // Move up (decrease y)
            break;
        case Direction::DOWN:
            head.second++;  // Move down (increase y)
            break;
        case Direction::LEFT:
            head.first--;   // Move left (decrease x)
            break;
        case Direction::RIGHT:
            head.first++;   // Move right (increase x)
            break;
    }
    
    // Add new head position
    body_.insert(body_.begin(), head);
    
    // Remove tail segment (last element)
    body_.pop_back();
}

/**
 * @brief Increases the length of the snake by one segment.
 * 
 * Adds a new segment to the end of the snake's body. This method is
 * typically called when the snake consumes food.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the position of the tail segment
    auto tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * Returns the coordinates of the snake's head segment.
 * 
 * @return std::pair<int, int> The x and y coordinates of the head
 */
std::pair<int, int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * Returns the number of segments that make up the snake's body.
 * 
 * @return size_t The length of the snake
 */
size_t Snake::get_length() const {
    return body_.size();
}