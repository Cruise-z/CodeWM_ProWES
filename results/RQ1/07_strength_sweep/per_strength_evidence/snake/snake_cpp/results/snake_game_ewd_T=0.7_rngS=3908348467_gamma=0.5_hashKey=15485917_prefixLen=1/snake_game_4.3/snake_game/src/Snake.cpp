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
 * @param initial_position The starting position of the snake (x, y)
 */
Snake::Snake(std::pair<int, int> initial_position) 
    : direction_(Direction::RIGHT) {
    body_.push_back(initial_position);
}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's head position based on its current direction.
 * The body follows the head.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }
    
    // Get the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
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
    
    // Shift all body segments one position forward
    for (size_t i = body_.size(); i > 0; --i) {
        if (i == 1) {
            body_[i-1] = head;
        } else {
            body_[i-1] = body_[i-2];
        }
    }
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Add a new segment at the tail position
    body_.push_back(body_.back());
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return int The number of segments in the snake
 */
int Snake::get_length() const {
    return static_cast<int>(body_.size());
}

/**
 * @brief Gets the current head position of the snake.
 * 
 * @return std::pair<int, int> The x, y coordinates of the snake's head
 */
std::pair<int, int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Gets all positions of the snake's body segments.
 * 
 * @return std::vector<std::pair<int, int>> Vector containing all body segment positions
 */
std::vector<std::pair<int, int>> Snake::get_body_positions() const {
    return body_;
}

/**
 * @brief Sets the direction of the snake's movement.
 * 
 * @param direction The new direction for the snake
 */
void Snake::set_direction(Direction direction) {
    direction_ = direction;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return Direction The current movement direction of the snake
 */
Direction Snake::get_direction() const {
    return direction_;
}