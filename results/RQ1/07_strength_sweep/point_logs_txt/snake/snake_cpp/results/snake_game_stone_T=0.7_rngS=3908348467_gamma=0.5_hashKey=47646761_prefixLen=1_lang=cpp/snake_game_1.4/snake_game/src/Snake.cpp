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
    
    // Calculate new head position based on current direction
    Position new_head = body_.front();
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
    
    // Add new head position to the front of the body
    body_.insert(body_.begin(), new_head);
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 */
void Snake::grow() {
    // Simply don't remove the tail - this effectively grows the snake
    // The tail removal happens in the Game loop when no food is eaten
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
    // Get the head position
    Position head = body_.front();
    
    // Check if head collides with any other body segment
    // Start from index 1 to avoid comparing head with itself
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head.x == body_[i].x && head.y == body_[i].y) {
            return true;
        }
    }
    
    return false;
}