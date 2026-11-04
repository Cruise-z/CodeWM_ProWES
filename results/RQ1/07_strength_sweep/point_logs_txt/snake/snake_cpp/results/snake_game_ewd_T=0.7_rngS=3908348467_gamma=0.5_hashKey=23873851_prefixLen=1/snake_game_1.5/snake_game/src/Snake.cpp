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
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize snake with default length at center of map
    body_.push_back(Position(10, 10));
}

/**
 * @brief Moves the snake in the current direction.
 * 
 * Updates the snake's position by adding a new head segment and removing
 * the tail segment, unless the snake is growing.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Get current head position
    Position head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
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
    
    // Add new head
    body_.insert(body_.begin(), head);
    
    // Remove tail (unless snake is growing)
    body_.pop_back();
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * Increases the snake's length by one segment. This typically happens
 * when the snake consumes food.
 */
void Snake::grow() {
    // Get current tail position
    Position tail = body_.back();
    
    // Add new segment at tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake's body.
 */
size_t Snake::get_length() const {
    return body_.size();
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The coordinates of the snake's head segment.
 */
Position Snake::get_head_position() const {
    if (body_.empty()) {
        return Position(0, 0);
    }
    return body_.front();
}

/**
 * @brief Sets the direction for the snake's next move.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::set_direction(Direction direction) {
    // Prevent 180-degree turns
    if ((direction_ == Direction::UP && direction == Direction::DOWN) ||
        (direction_ == Direction::DOWN && direction == Direction::UP) ||
        (direction_ == Direction::LEFT && direction == Direction::RIGHT) ||
        (direction_ == Direction::RIGHT && direction == Direction::LEFT)) {
        return;
    }
    
    direction_ = direction;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return Direction The direction the snake is currently moving.
 */
Direction Snake::get_direction() const {
    return direction_;
}