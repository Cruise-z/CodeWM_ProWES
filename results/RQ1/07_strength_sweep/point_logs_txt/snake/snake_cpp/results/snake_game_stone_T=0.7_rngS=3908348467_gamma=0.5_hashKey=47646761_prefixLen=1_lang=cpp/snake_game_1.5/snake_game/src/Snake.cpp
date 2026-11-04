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
 * @param initial_position Starting position of the snake
 */
Snake::Snake(const Position& initial_position)
    : current_direction_(Direction::RIGHT) {
    body_.push_back(initial_position);
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * @param direction Direction to move the snake
 */
void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Get current head position
    Position head = body_.front();
    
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
    
    // Add new head position
    body_.insert(body_.begin(), head);
    
    // Remove tail (unless growing)
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 */
void Snake::grow() {
    // Get current tail position
    Position tail = body_.back();
    
    // Add new segment at the tail
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position of the snake's head
 */
Position Snake::getPosition() const {
    return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return Length of the snake
 */
size_t Snake::getLength() const {
    return body_.size();
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return True if collision occurred, false otherwise
 */
bool Snake::checkSelfCollision() const {
    Position head = body_.front();
    
    // Check if head collides with any body segment (excluding head itself)
    for (size_t i = 1; i < body_.size(); ++i) {
        if (body_[i].x == head.x && body_[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}