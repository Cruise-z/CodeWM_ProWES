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
 * @param initial_position Initial position of the snake's head
 */
Snake::Snake(const Point& initial_position)
    : segments_{initial_position},
      current_direction_(Direction::RIGHT) {
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by moving its head one step in the given
 * direction. The body follows the head's movement.
 * 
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
    
    // Remove tail segment (unless snake is growing)
    segments_.pop_back();
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * Adds a new segment to the snake's body at the tail position.
 * This is typically called when the snake consumes food.
 */
void Snake::grow() {
    // Get current tail position
    Point tail = segments_.back();
    
    // Add new segment at tail position
    segments_.push_back(tail);
}

/**
 * @brief Gets the current positions of all segments of the snake.
 * 
 * @return Vector of points representing each segment's position
 */
const std::vector<Point>& Snake::get_position() const {
    return segments_;
}