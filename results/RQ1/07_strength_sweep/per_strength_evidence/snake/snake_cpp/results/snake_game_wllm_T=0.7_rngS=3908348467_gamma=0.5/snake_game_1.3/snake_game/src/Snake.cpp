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
 * @param initial_length Initial length of the snake
 */
Snake::Snake(const Position& initial_position, uint32_t initial_length)
    : current_direction_(Direction::RIGHT) {
    if (initial_length == 0) {
        throw std::invalid_argument("Initial length must be greater than 0");
    }
    
    // Initialize snake segments with the initial position repeated 'initial_length' times
    segments_.reserve(initial_length);
    for (uint32_t i = 0; i < initial_length; ++i) {
        segments_.push_back(initial_position);
    }
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the given direction.
 * 
 * @param direction Direction to move the snake
 */
void Snake::Move(Direction direction) {
    if (segments_.empty()) {
        return;
    }
    
    // Store the current head position
    Position head = segments_.front();
    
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
    
    // Update direction
    current_direction_ = direction;
    
    // Add new head position
    segments_.insert(segments_.begin(), head);
    
    // Remove tail (unless growing)
    // Note: In a full implementation, this would depend on whether the snake grew
    // For now, we assume the snake doesn't grow unless explicitly told to
    // In the actual game logic, this behavior is handled by the Rules class
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::Grow() {
    if (segments_.empty()) {
        return;
    }
    
    // Get the last segment (tail)
    Position tail = segments_.back();
    
    // Add the tail segment again (effectively growing by one)
    segments_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position of the snake's head
 */
Position Snake::GetPosition() const {
    if (segments_.empty()) {
        return Position(0, 0);
    }
    return segments_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return Length of the snake
 */
uint32_t Snake::GetLength() const {
    return static_cast<uint32_t>(segments_.size());
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return True if the snake has collided with itself, false otherwise
 */
bool Snake::HasCollidedWithSelf() const {
    if (segments_.size() < 2) {
        return false;
    }
    
    // Get the head position
    Position head = segments_.front();
    
    // Check if head collides with any other segment (excluding the head itself)
    // We start from index 1 since index 0 is the head
    for (size_t i = 1; i < segments_.size(); ++i) {
        if (segments_[i].x == head.x && segments_[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}