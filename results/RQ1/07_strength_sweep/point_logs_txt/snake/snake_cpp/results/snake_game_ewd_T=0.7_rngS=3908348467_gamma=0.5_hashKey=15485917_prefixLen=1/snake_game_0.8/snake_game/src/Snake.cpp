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
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize snake with three segments forming a horizontal line
    positions_.push_back(Point(0, 0));
    positions_.push_back(Point(1, 0));
    positions_.push_back(Point(2, 0));
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's head position based on the current direction.
 * The body follows the head in the next update cycle.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    // Update direction
    direction_ = direction;
    
    // Calculate new head position based on current direction
    Point newHead = positions_[0];  // Get current head position
    
    switch (direction_) {
        case Direction::UP:
            newHead.y -= 1;
            break;
        case Direction::DOWN:
            newHead.y += 1;
            break;
        case Direction::LEFT:
            newHead.x -= 1;
            break;
        case Direction::RIGHT:
            newHead.x += 1;
            break;
    }
    
    // Shift all positions down by one (body follows head)
    for (size_t i = positions_.size(); i > 0; --i) {
        if (i > 0) {
            positions_[i] = positions_[i - 1];
        }
    }
    
    // Set new head position
    positions_[0] = newHead;
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method should be called when the snake consumes food to increase its length.
 */
void Snake::grow() {
    // Add new segment at the tail (last position)
    if (!positions_.empty()) {
        positions_.push_back(positions_.back());
    }
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Point representing the head position
 */
Point Snake::getPosition() const {
    if (positions_.empty()) {
        return Point(0, 0);
    }
    return positions_[0];
}

/**
 * @brief Gets the current positions of all segments of the snake.
 * 
 * @return vector<Point> containing all segment positions
 */
std::vector<Point> Snake::getPositions() const {
    return positions_;
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position New head position
 */
void Snake::setPosition(const Point& position) {
    if (!positions_.empty()) {
        positions_[0] = position;
    }
}