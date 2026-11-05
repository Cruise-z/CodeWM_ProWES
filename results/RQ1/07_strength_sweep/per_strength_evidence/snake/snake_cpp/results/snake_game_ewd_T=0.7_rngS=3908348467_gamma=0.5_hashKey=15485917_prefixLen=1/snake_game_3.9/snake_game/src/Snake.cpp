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
    // Prevent 180-degree turns
    if ((direction == Direction::UP && current_direction_ == Direction::DOWN) ||
        (direction == Direction::DOWN && current_direction_ == Direction::UP) ||
        (direction == Direction::LEFT && current_direction_ == Direction::RIGHT) ||
        (direction == Direction::RIGHT && current_direction_ == Direction::LEFT)) {
        return;
    }

    current_direction_ = direction;

    // Get the current head position
    Point head = segments_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.y -= 1;
            break;
        case Direction::DOWN:
            head.y += 1;
            break;
        case Direction::LEFT:
            head.x -= 1;
            break;
        case Direction::RIGHT:
            head.x += 1;
            break;
    }
    
    // Insert new head position at the beginning
    segments_.insert(segments_.begin(), head);
    
    // Remove the tail (unless we're growing)
    segments_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail
 */
void Snake::grow() {
    // Get the current tail position
    Point tail = segments_.back();
    
    // Add a new segment at the tail position (keeping same position)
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