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

/**
 * @brief Constructs a new Snake instance with initial position
 * @param initial_position Starting position of the snake
 */
Snake::Snake(const Point& initial_position)
    : segments_({initial_position}), current_direction_(Direction::RIGHT) {}

/**
 * @brief Moves the snake in the specified direction
 * @param direction Direction to move the snake
 */
void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Get current head position
    Point head = segments_.front();
    
    // Calculate new head position based on direction
    Point new_head;
    switch (direction) {
        case Direction::UP:
            new_head = Point(head.x, head.y - 1);
            break;
        case Direction::DOWN:
            new_head = Point(head.x, head.y + 1);
            break;
        case Direction::LEFT:
            new_head = Point(head.x - 1, head.y);
            break;
        case Direction::RIGHT:
            new_head = Point(head.x + 1, head.y);
            break;
    }
    
    // Insert new head position at beginning of segments
    segments_.insert(segments_.begin(), new_head);
    
    // Remove tail segment (unless snake is growing)
    segments_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail
 */
void Snake::grow() {
    // Get current tail position
    Point tail = segments_.back();
    
    // Add new segment at tail position (snake grows by one segment)
    segments_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head
 * @return Current head position
 */
Point Snake::getPosition() const {
    if (segments_.empty()) {
        throw std::runtime_error("Snake has no segments");
    }
    return segments_.front();
}

/**
 * @brief Gets the current length of the snake
 * @return Length of the snake
 */
std::size_t Snake::getLength() const {
    return segments_.size();
}