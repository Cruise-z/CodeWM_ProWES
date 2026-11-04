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
 * @param start_position Initial position of the snake's head
 * @param initial_length Initial length of the snake (default: 3)
 */
Snake::Snake(const Point& start_position, uint8_t initial_length)
    : current_direction_(Direction::RIGHT) {
    // Validate initial length
    if (initial_length == 0) {
        throw std::invalid_argument("Initial snake length must be greater than 0");
    }
    
    // Initialize snake body with the starting position
    body_.clear();
    body_.reserve(initial_length);
    
    // Add the head
    body_.push_back(start_position);
    
    // Add the rest of the body segments
    for (uint8_t i = 1; i < initial_length; ++i) {
        body_.push_back(Point(start_position.x - i, start_position.y));
    }
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * @param direction Direction to move the snake
 */
void Snake::Move(Direction direction) {
    // Prevent 180-degree turns
    if ((direction == Direction::UP && current_direction_ == Direction::DOWN) ||
        (direction == Direction::DOWN && current_direction_ == Direction::UP) ||
        (direction == Direction::LEFT && current_direction_ == Direction::RIGHT) ||
        (direction == Direction::RIGHT && current_direction_ == Direction::LEFT)) {
        return;
    }
    
    current_direction_ = direction;
    
    // Calculate new head position based on direction
    Point new_head = body_[0];
    switch (direction) {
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
    
    // Insert new head at the beginning of the body
    body_.insert(body_.begin(), new_head);
    
    // Remove the tail (last element) to maintain length
    body_.pop_back();
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * The snake grows by adding a new segment at its tail.
 */
void Snake::Grow() {
    // Get the position of the tail
    Point tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current head position of the snake.
 * 
 * @return Point representing the head position
 */
Point Snake::GetHead() const {
    if (body_.empty()) {
        return Point{0, 0};
    }
    return body_[0];
}

/**
 * @brief Gets the current body segments of the snake.
 * 
 * @return Vector of Points representing the snake's body segments
 */
std::vector<Point> Snake::GetBody() const {
    return body_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return true if collision detected, false otherwise
 */
bool Snake::HasSelfCollision() const {
    if (body_.size() < 2) {
        return false;
    }
    
    // Check if the head collides with any part of the body
    Point head = body_[0];
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head.x == body_[i].x && head.y == body_[i].y) {
            return true;
        }
    }
    
    return false;
}