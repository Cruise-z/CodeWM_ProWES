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
 * Initializes the snake with a default starting position and direction.
 */
Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize snake body with default positions
    body_.reserve(kInitialLength);
    for (size_t i = 0; i < kInitialLength; ++i) {
        body_.push_back(Point(static_cast<int>(kInitialLength - 1 - i), 0));
    }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's head position based on its current direction.
 * The body segments follow the head in the movement sequence.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Save current head position
    Point old_head = body_.front();
    
    // Calculate new head position based on direction
    Point new_head = old_head;
    switch (direction_) {
        case Direction::UP:
            new_head.y -= 1;
            break;
        case Direction::DOWN:
            new_head.y += 1;
            break;
        case Direction::LEFT:
            new_head.x -= 1;
            break;
        case Direction::RIGHT:
            new_head.x += 1;
            break;
    }
    
    // Shift all body segments forward
    for (size_t i = body_.size() - 1; i > 0; --i) {
        body_[i] = body_[i - 1];
    }
    
    // Set new head position
    body_.front() = new_head;
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Add new segment at the tail (last element)
    Point tail = body_.back();
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Point representing the head position
 */
Point Snake::getPosition() const {
    if (body_.empty()) {
        return Point(0, 0);
    }
    return body_.front();
}

/**
 * @brief Sets the snake's current direction.
 * 
 * @param direction New direction for the snake
 */
void Snake::setDirection(Direction direction) {
    // Prevent 180-degree turns (can't reverse directly)
    if ((direction == Direction::UP && direction_ != Direction::DOWN) ||
        (direction == Direction::DOWN && direction_ != Direction::UP) ||
        (direction == Direction::LEFT && direction_ != Direction::RIGHT) ||
        (direction == Direction::RIGHT && direction_ != Direction::LEFT)) {
        direction_ = direction;
    }
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return Direction enum representing the current direction
 */
Direction Snake::getDirection() const {
    return direction_;
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return Size_t representing the number of segments in the snake
 */
size_t Snake::getLength() const {
    return body_.size();
}