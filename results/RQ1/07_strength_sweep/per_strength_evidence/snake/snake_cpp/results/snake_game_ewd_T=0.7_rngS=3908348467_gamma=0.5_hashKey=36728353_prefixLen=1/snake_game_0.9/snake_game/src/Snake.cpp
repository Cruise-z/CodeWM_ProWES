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
 * @brief Default constructor for Snake.
 * 
 * Initializes the snake with a default size and direction.
 */
Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize snake body with default positions
    body_.clear();
    for (int i = 0; i < kInitialSize; ++i) {
        body_.push_back({kInitialSize - i, 0});
    }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * The head moves one position forward, and the tail segment is removed.
 * If the snake grows, the tail segment is not removed.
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

    // Insert new head at the beginning
    body_.insert(body_.begin(), head);

    // Remove the last segment (tail)
    body_.pop_back();
}

/**
 * @brief Makes the snake grow by adding a new segment at the tail.
 * 
 * This is typically called when the snake consumes food.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }

    // Get the current tail position
    auto tail = body_.back();

    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Sets the current direction of the snake.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::setDirection(Direction direction) {
    // Prevent 180-degree turns
    if ((direction_ == Direction::UP && direction == Direction::DOWN) ||
        (direction_ == Direction::DOWN && direction == Direction::UP) ||
        (direction_ == Direction::LEFT && direction == Direction::RIGHT) ||
        (direction_ == Direction::RIGHT && direction == Direction::LEFT)) {
        return;
    }
    
    direction_ = direction;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return The current direction of the snake.
 */
Snake::Direction Snake::getDirection() const {
    return direction_;
}

/**
 * @brief Gets the position of the snake's head.
 * 
 * @return The coordinates of the snake's head as a pair (x, y).
 */
std::pair<int, int> Snake::getHeadPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Gets all positions of the snake's body segments.
 * 
 * @return A vector containing all body segment positions.
 */
const std::vector<std::pair<int, int>>& Snake::getBody() const {
    return body_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return True if the snake's head has collided with any body segment, false otherwise.
 */
bool Snake::checkSelfCollision() const {
    if (body_.size() < 2) {
        return false;
    }

    auto head = body_.front();
    // Start from index 1 to skip the head
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    return false;
}