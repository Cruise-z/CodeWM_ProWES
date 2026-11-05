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
 * @brief Constructs a new Snake instance with default parameters.
 * 
 * Initializes the snake with a starting position at (0, 0),
 * direction set to UP, and length of 1.
 */
Snake::Snake()
    : head_{0, 0},
      direction_(Direction::UP),
      body_(),
      length_(1) {
    body_.push_back(head_);
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's head position based on its current direction.
 * The body segments follow the head.
 */
void Snake::move() {
    // Save current head position as previous head
    Position prev_head = head_;
    
    // Calculate new head position based on direction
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
    
    // Update body positions
    // Shift all body segments one position forward
    for (size_t i = body_.size(); i > 0; --i) {
        if (i == 1) {
            body_[i-1] = prev_head;
        } else {
            body_[i-1] = body_[i-2];
        }
    }
    
    // Update head position
    body_[0] = head_;
}

/**
 * @brief Increases the snake's length by one segment.
 * 
 * Called when the snake consumes food. Adds a new segment
 * at the tail of the snake.
 */
void Snake::grow() {
    // Get the last segment (tail) position
    Position tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
    
    // Increase length
    length_ = static_cast<uint16_t>(body_.size());
}

/**
 * @brief Sets the direction of the snake.
 * 
 * @param direction New direction for the snake
 */
void Snake::set_direction(Direction direction) {
    direction_ = direction;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return Current direction of the snake
 */
Direction Snake::get_direction() const {
    return direction_;
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position New head position
 */
void Snake::set_position(Position position) {
    head_ = position;
    body_.clear();
    body_.push_back(head_);
    length_ = 1;
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Current head position
 */
Position Snake::get_position() const {
    return head_;
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return Length of the snake
 */
uint16_t Snake::get_length() const {
    return length_;
}