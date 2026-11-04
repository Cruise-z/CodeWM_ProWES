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
 * The snake starts with a single segment at position (0, 0).
 */
Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize with a single segment at origin
    body_.push_back({0, 0});
}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The head moves forward while the tail follows.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }
    
    // Get the current head position
    Position head = body_.front();
    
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
    
    // Shift all body segments
    // Move each segment to the position of the previous segment
    for (size_t i = body_.size(); i > 0; --i) {
        if (i == 1) {
            // Move the head to the new calculated position
            body_[0] = head;
        } else {
            // Move the segment to the position of the next segment
            body_[i-1] = body_[i-2];
        }
    }
}

/**
 * @brief Increases the length of the snake by one segment.
 * 
 * This method should be called when the snake consumes food.
 * The snake's body grows by adding a new segment at the tail.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the tail position (last segment)
    Position tail = body_.back();
    
    // Add new segment at tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake's body
 */
size_t Snake::getLength() const {
    return body_.size();
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The (x, y) coordinates of the snake's head
 */
Snake::Position Snake::getPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position The new (x, y) coordinates for the snake's head
 */
void Snake::setPosition(const Position& position) {
    if (body_.empty()) {
        body_.push_back(position);
    } else {
        body_.front() = position;
    }
}