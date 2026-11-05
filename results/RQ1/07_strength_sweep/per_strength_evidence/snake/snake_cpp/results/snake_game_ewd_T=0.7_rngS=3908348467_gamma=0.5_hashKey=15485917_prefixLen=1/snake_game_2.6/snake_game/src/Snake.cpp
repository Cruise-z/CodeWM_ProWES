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
 * Initializes the snake with a default starting position and direction.
 */
Snake::Snake()
    : head_(Point(10, 10)),
      direction_(Direction::RIGHT),
      body_({Point(10, 10)}),
      kDefaultLength(1) {
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's head position based on its current direction.
 * The rest of the body follows the head.
 */
void Snake::move() {
    // Save current head position
    Point old_head = head_;
    
    // Calculate new head position based on direction
    switch (direction_) {
        case Direction::UP:
            head_.y -= 1;
            break;
        case Direction::DOWN:
            head_.y += 1;
            break;
        case Direction::LEFT:
            head_.x -= 1;
            break;
        case Direction::RIGHT:
            head_.x += 1;
            break;
    }
    
    // Shift body segments
    if (!body_.empty()) {
        // Move each body segment to the position of the previous segment
        for (size_t i = body_.size(); i > 0; --i) {
            if (i == 1) {
                body_[i-1] = old_head;
            } else {
                body_[i-1] = body_[i-2];
            }
        }
    }
    
    // Add new head position to body
    body_.push_back(head_);
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method should be called when the snake consumes food.
 */
void Snake::grow() {
    // In a simple implementation, we just add a new segment at the end
    // In a more complex version, we might want to keep the tail segment
    // but for now, we'll just ensure the body grows with the new head position
    body_.push_back(body_.back());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Point representing the head position
 */
Point Snake::get_position() const {
    return head_;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return Direction enum value representing the current direction
 */
Direction Snake::get_direction() const {
    return direction_;
}

/**
 * @brief Sets the direction of the snake.
 * 
 * @param direction New direction for the snake
 */
void Snake::set_direction(Direction direction) {
    // Prevent 180-degree turns (can't reverse directly)
    if ((direction == Direction::UP && direction_ != Direction::DOWN) ||
        (direction == Direction::DOWN && direction_ != Direction::UP) ||
        (direction == Direction::LEFT && direction_ != Direction::RIGHT) ||
        (direction == Direction::RIGHT && direction_ != Direction::LEFT)) {
        direction_ = direction;
    }
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position New head position
 */
void Snake::set_position(Point position) {
    head_ = position;
    body_.clear();
    body_.push_back(position);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return int representing the number of segments in the snake
 */
int Snake::get_length() const {
    return static_cast<int>(body_.size());
}