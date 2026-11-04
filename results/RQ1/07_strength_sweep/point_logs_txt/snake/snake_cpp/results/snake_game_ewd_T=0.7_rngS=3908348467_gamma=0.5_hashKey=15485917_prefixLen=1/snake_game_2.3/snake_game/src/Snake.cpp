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
 * Initializes the snake with a starting position.
 * 
 * @param start_position The initial position of the snake's head.
 */
Snake::Snake(const Point& start_position)
    : direction_(Direction::RIGHT), body_{start_position} {}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's position by moving its head one unit in the
 * current direction. The body follows the head.
 */
void Snake::move() {
    // Get the current head position
    Point head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case Direction::UP:
            head.second -= 1;
            break;
        case Direction::DOWN:
            head.second += 1;
            break;
        case Direction::LEFT:
            head.first -= 1;
            break;
        case Direction::RIGHT:
            head.first += 1;
            break;
    }
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the last segment (tail) to maintain snake length
    body_.pop_back();
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * Increases the length of the snake by adding a new segment at the tail.
 * This is typically called when the snake consumes food.
 */
void Snake::grow() {
    // Get the current tail position
    Point tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The coordinates of the snake's head.
 */
const Point& Snake::get_head() const {
    return body_.front();
}

/**
 * @brief Gets the current positions of all segments of the snake.
 * 
 * @return A vector containing the coordinates of all snake segments.
 */
const std::vector<Point>& Snake::get_body() const {
    return body_;
}

/**
 * @brief Sets the direction of the snake's movement.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::set_direction(Direction direction) {
    direction_ = direction;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return The current direction of the snake.
 */
Direction Snake::get_direction() const {
    return direction_;
}