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
 * @param start_position The initial position of the snake's head
 */
Snake::Snake(const Point& start_position)
    : body_{start_position}, direction_(Direction::RIGHT) {
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's head position based on the given direction.
 * The body follows the head's movement.
 * 
 * @param direction The direction to move the snake
 */
void Snake::Move(Direction direction) {
    // Update direction
    direction_ = direction;
    
    // Calculate new head position based on current direction
    Point new_head = body_.front();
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
    
    // Shift body segments (move each segment to the position of the previous one)
    // This effectively moves the snake forward
    for (size_t i = body_.size(); i > 0; --i) {
        if (i > 0) {
            body_[i] = body_[i - 1];
        }
    }
    
    // Place new head at the front
    body_[0] = new_head;
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::Grow() {
    // Add a new segment at the tail position (last element in vector)
    body_.push_back(body_.back());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Point representing the head position
 */
Point Snake::GetPosition() const {
    return body_.front();
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position New head position
 */
void Snake::SetPosition(const Point& position) {
    body_.front() = position;
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return uint32_t The number of segments in the snake
 */
uint32_t Snake::GetLength() const {
    return static_cast<uint32_t>(body_.size());
}