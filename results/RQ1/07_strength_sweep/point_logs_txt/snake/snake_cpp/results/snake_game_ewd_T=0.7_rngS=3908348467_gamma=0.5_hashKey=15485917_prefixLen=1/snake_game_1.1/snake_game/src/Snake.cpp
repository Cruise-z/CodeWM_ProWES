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
 * @brief Constructs a new Snake instance with default starting position.
 * 
 * Initializes the snake with a single segment at the center of a 20x20 map.
 */
Snake::Snake() : Snake({10, 10}) {}

/**
 * @brief Constructs a new Snake instance with custom starting position.
 * 
 * @param start_position The initial position of the snake's head
 */
explicit Snake::Snake(const Position& start_position)
    : head_(start_position),
      body_(),
      direction_(Direction::RIGHT) {
    // Initialize body with single segment at head position
    body_.push_back(head_);
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's head position and shifts all body segments accordingly.
 */
void Snake::move() {
    // Store current head position as previous head
    Position prev_head = head_;
    
    // Move head according to current direction
    switch (direction_) {
        case Direction::UP:
            head_.y--;
            break;
        case Direction::DOWN:
            head_.y++;
            break;
        case Direction::LEFT:
            head_.x--;
            break;
        case Direction::RIGHT:
            head_.x++;
            break;
    }
    
    // Shift body segments: each segment takes position of the previous one
    if (!body_.empty()) {
        // Move body segments
        for (size_t i = body_.size(); i > 0; --i) {
            if (i == 1) {
                body_[i-1] = prev_head;
            } else {
                body_[i-1] = body_[i-2];
            }
        }
        // Update head position in body vector
        body_[0] = head_;
    }
}

/**
 * @brief Increases the length of the snake by one segment.
 * 
 * Adds a new segment at the tail of the snake.
 */
void Snake::grow() {
    // Add a new segment at the tail position
    if (!body_.empty()) {
        Position tail = body_.back();
        body_.push_back(tail);
    } else {
        // If no body segments exist, this shouldn't happen in normal gameplay,
        // but we'll handle it gracefully
        body_.push_back(head_);
    }
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake
 */
size_t Snake::get_length() const {
    return body_.size();
}

/**
 * @brief Gets the position of the snake's head.
 * 
 * @return The head position of the snake
 */
Position Snake::get_head_position() const {
    return head_;
}

/**
 * @brief Sets the snake's head position.
 * 
 * @param position The new head position
 */
void Snake::set_position(const Position& position) {
    head_ = position;
    // Ensure body reflects new head position
    if (!body_.empty()) {
        body_[0] = head_;
    }
}