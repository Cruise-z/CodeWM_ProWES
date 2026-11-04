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
Snake::Snake(const Position& start_position)
    : body_{start_position},
      direction_(Direction::RIGHT) {
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the current direction.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    // Update direction
    direction_ = direction;
    
    // Get current head position
    Position head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.y--;
            break;
        case Direction::DOWN:
            head.y++;
            break;
        case Direction::LEFT:
            head.x--;
            break;
        case Direction::RIGHT:
            head.x++;
            break;
    }
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the tail (last segment) to maintain snake length
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::grow() {
    // Get the current tail position
    Position tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The position of the snake's head
 */
Position Snake::get_position() const {
    return body_.front();
}

/**
 * @brief Gets the entire body of the snake.
 * 
 * @return A vector containing all positions occupied by the snake
 */
std::vector<Position> Snake::get_body() const {
    return body_;
}