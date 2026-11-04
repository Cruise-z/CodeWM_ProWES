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
 * @brief Constructs a new Snake instance with an initial position.
 * 
 * @param initial_position The starting position of the snake's head
 */
Snake::Snake(const Point& initial_position) {
    body_.push_back(initial_position);
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * @param direction The direction to move (up, down, left, right)
 */
void Snake::Move(const Point& direction) {
    if (body_.empty()) {
        return;
    }
    
    // Calculate new head position
    Point new_head = body_[0];
    new_head.x += direction.x;
    new_head.y += direction.y;
    
    // Insert new head at the beginning of the body
    body_.insert(body_.begin(), new_head);
    
    // Remove the tail (last segment) to maintain snake length
    body_.pop_back();
}

/**
 * @brief Makes the snake grow by adding a new segment at the tail.
 */
void Snake::Grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the position of the tail (last segment)
    Point tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current head position of the snake.
 * 
 * @return The head position as a Point
 */
const Point& Snake::GetHead() const {
    if (body_.empty()) {
        // Return a default point if snake is empty
        static const Point kEmptySnakePoint{0, 0};
        return kEmptySnakePoint;
    }
    return body_[0];
}

/**
 * @brief Gets the current body segments of the snake.
 * 
 * @return Vector of Points representing snake body segments
 */
const std::vector<Point>& Snake::GetBody() const {
    return body_;
}