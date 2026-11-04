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
 * @param initial_position Initial position of the snake's head
 */
Snake::Snake(const Point& initial_position)
    : body_({initial_position}), direction_(Direction::RIGHT) {}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's body by adding a new head segment and removing the tail.
 * The snake's head moves according to its current direction.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }
    
    // Get the current head position
    Point new_head = body_.front();
    
    // Calculate new head position based on direction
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
    
    // Add new head position to the front of the body
    body_.insert(body_.begin(), new_head);
    
    // Remove the tail (last element)
    body_.pop_back();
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
    
    // Get the current tail position
    Point tail = body_.back();
    
    // Add a new segment at the tail position (snake grows by extending tail)
    body_.push_back(tail);
}

/**
 * @brief Gets the current body segments of the snake.
 * 
 * @return const std::vector<Point>& Reference to the snake's body segments
 */
const std::vector<Point>& Snake::getBody() const {
    return body_;
}

/**
 * @brief Gets the current head position of the snake.
 * 
 * @return Point The current head position
 */
Point Snake::getHead() const {
    if (body_.empty()) {
        return Point{0, 0};  // Return default point if snake is empty
    }
    return body_.front();
}

/**
 * @brief Sets the direction of the snake's movement.
 * 
 * @param direction New direction for the snake
 */
void Snake::setDirection(Direction direction) {
    direction_ = direction;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return Direction Current movement direction
 */
Direction Snake::getDirection() const {
    return direction_;
}