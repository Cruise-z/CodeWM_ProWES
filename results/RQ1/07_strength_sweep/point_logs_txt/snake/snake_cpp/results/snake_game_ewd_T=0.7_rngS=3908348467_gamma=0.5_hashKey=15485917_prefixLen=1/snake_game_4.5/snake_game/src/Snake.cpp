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
Snake::Snake(std::pair<int, int> start_position) 
    : current_direction_(Direction::RIGHT) {
    body_.push_back(start_position);
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by moving its head one step in the given
 * direction. The rest of the body follows the head.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Get the current head position
    auto head_position = body_.front();
    
    // Calculate the new head position based on the direction
    switch (direction) {
        case Direction::UP:
            head_position.second -= 1;
            break;
        case Direction::DOWN:
            head_position.second += 1;
            break;
        case Direction::LEFT:
            head_position.first -= 1;
            break;
        case Direction::RIGHT:
            head_position.first += 1;
            break;
    }
    
    // Shift all body segments one position forward
    // (The last segment is removed, and the new head is added)
    body_.pop_back();  // Remove the tail segment
    body_.insert(body_.begin(), head_position);  // Insert new head
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, increasing its
 * length by one segment.
 */
void Snake::grow() {
    // Get the current tail position
    auto tail_position = body_.back();
    
    // Add a new segment at the tail position (keeping the same position)
    body_.push_back(tail_position);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake
 */
int Snake::get_length() const {
    return static_cast<int>(body_.size());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The coordinates of the snake's head as a pair (x, y)
 */
std::pair<int, int> Snake::get_head_position() const {
    return body_.front();
}

/**
 * @brief Gets all positions of the snake's body segments.
 * 
 * @return A vector containing all body segment positions
 */
std::vector<std::pair<int, int>> Snake::get_body_positions() const {
    return body_;
}