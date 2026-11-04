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
 * @param initial_position Starting position of the snake's head
 */
Snake::Snake(const Point& initial_position) 
    : body_({initial_position}), 
      current_direction_(Direction::RIGHT) {}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's body positions by shifting each segment forward
 * and adding a new head segment at the front.
 * 
 * @param direction Direction to move the snake
 */
void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Calculate the new head position based on the current direction
    Point new_head = body_.front();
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
    
    // Add the new head position to the beginning of the body
    body_.insert(body_.begin(), new_head);
    
    // Remove the last segment (tail) to simulate movement
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::grow() {
    // Get the position of the tail (last segment)
    Point tail = body_.back();
    
    // Add a new segment at the tail position (snake grows by staying at the same position)
    body_.push_back(tail);
}

/**
 * @brief Gets the current body segments of the snake.
 * 
 * @return const std::vector<Point>& Reference to the snake's body segments
 */
const std::vector<Point>& Snake::getBody() const {
    return body_;
}

/**
 * @brief Checks if the snake's head collides with its own body.
 * 
 * @return true if collision detected, false otherwise
 */
bool Snake::checkSelfCollision() const {
    // Get the head position
    Point head = body_.front();
    
    // Check if any body segment (excluding the head) matches the head position
    auto head_it = std::find_if(body_.begin() + 1, body_.end(),
                                [&head](const Point& segment) {
                                    return segment == head;
                                });
    
    // If we found a match, there's a collision
    return head_it != body_.end();
}