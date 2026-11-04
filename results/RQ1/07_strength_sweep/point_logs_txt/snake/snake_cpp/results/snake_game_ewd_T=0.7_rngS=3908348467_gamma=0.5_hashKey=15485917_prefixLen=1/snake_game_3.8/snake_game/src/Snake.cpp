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
    switch (direction) {
        case Direction::UP:
            head.y--;
            break;
        case Direction::DOWN:
            head.y++;
            break;
        case Direction::LEFT:
            head.x--;
            break;
        case Direction::RIGHT:
            head.x++;
            break;
    }
    
    // Insert new head position at beginning
    segments_.insert(segments_.begin(), head);
    
    // Remove tail segment (unless growing)
    segments_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail
 */
void Snake::grow() {
    // Get current tail position
    Point tail = segments_.back();
    
    // Add new segment at tail position
    segments_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head
 * @return Current head position
 */
Point Snake::getPosition() const {
    return segments_.front();
}

/**
 * @brief Gets the current length of the snake
 * @return Length of the snake
 */
std::size_t Snake::getLength() const {
    return segments_.size();
}