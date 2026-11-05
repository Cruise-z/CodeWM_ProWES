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
 * @param initial_position The initial position of the snake's head
 */
Snake::Snake(std::pair<int, int> initial_position)
    : body_({initial_position}), current_direction_(Direction::RIGHT) {}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by moving its head in the given direction.
 * The rest of the body follows the head.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Get the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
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
    
    // Add the new head position to the front of the body
    body_.insert(body_.begin(), head);
    
    // Remove the last segment (tail) to simulate movement
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::grow() {
    // Get the current tail position
    auto tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The coordinates of the snake's head as a pair (x, y)
 */
std::pair<int, int> Snake::getHeadPosition() const {
    return body_.front();
}

/**
 * @brief Gets all positions of the snake's body segments.
 * 
 * @return A vector of pairs representing each body segment's coordinates
 */
std::vector<std::pair<int, int>> Snake::getBodySegments() const {
    return body_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return true if the snake's head has collided with any body segment, false otherwise
 */
bool Snake::isSelfCollided() const {
    // Get the head position
    auto head = body_.front();
    
    // Check if head position matches any body segment (excluding head itself)
    return std::any_of(body_.begin() + 1, body_.end(),
                       [&head](const std::pair<int, int>& segment) {
                           return segment.first == head.first && segment.second == head.second;
                       });
}