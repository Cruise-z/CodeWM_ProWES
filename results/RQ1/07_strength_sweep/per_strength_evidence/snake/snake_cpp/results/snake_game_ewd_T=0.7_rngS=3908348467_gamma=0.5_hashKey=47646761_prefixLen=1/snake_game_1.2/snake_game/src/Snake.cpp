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
 * Initializes the snake with a starting position and default direction.
 * 
 * @param initial_position The starting position of the snake as [x, y].
 */
Snake::Snake(const std::vector<std::int32_t>& initial_position)
    : position_(initial_position),
      direction_(Direction::RIGHT),
      body_({initial_position}) {
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 */
void Snake::move() {
    // Calculate new head position based on current direction
    std::vector<std::int32_t> new_head = position_;
    
    switch (direction_) {
        case Direction::UP:
            new_head[1] -= 1;
            break;
        case Direction::DOWN:
            new_head[1] += 1;
            break;
        case Direction::LEFT:
            new_head[0] -= 1;
            break;
        case Direction::RIGHT:
            new_head[0] += 1;
            break;
    }
    
    // Update head position
    position_ = new_head;
    
    // Add new head to body
    body_.insert(body_.begin(), new_head);
    
    // Remove tail (unless snake is growing)
    if (body_.size() > 1) {
        body_.pop_back();
    }
}

/**
 * @brief Changes the direction of the snake.
 * 
 * @param direction The new direction to set for the snake.
 */
void Snake::set_direction(Direction direction) {
    // Prevent 180-degree turns
    if ((direction == Direction::UP && direction_ != Direction::DOWN) ||
        (direction == Direction::DOWN && direction_ != Direction::UP) ||
        (direction == Direction::LEFT && direction_ != Direction::RIGHT) ||
        (direction == Direction::RIGHT && direction_ != Direction::LEFT)) {
        direction_ = direction;
    }
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return The current direction of the snake.
 */
Direction Snake::get_direction() const {
    return direction_;
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The position of the snake's head as [x, y].
 */
std::vector<std::int32_t> Snake::get_position() const {
    return position_;
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * This method should be called when the snake consumes food.
 */
void Snake::grow() {
    // Add a new segment at the tail position
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}