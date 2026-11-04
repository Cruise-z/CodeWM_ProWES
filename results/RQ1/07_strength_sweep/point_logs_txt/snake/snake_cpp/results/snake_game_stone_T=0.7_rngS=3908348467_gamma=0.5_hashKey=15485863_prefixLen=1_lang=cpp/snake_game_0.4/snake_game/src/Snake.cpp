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
 * @param start_position Initial position of the snake's head.
 */
Snake::Snake(const Point& start_position)
    : body_{start_position},
      current_direction_(Direction::RIGHT) {
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by moving its head in the given direction.
 * The body follows the head's movement.
 * 
 * @param direction Direction to move the snake.
 */
void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Get the current head position
    Point head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.y -= 1;
            break;
        case Direction::DOWN:
            head.y += 1;
            break;
        case Direction::LEFT:
            head.x -= 1;
            break;
        case Direction::RIGHT:
            head.x += 1;
            break;
    }
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the tail (last element) to maintain snake length
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, extending its length.
 */
void Snake::grow() {
    // Get the current tail position
    Point tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Point representing the head's position.
 */
Point Snake::getPosition() const {
    return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return uint16_t representing the number of segments in the snake.
 */
uint16_t Snake::getLength() const {
    return static_cast<uint16_t>(body_.size());
}

/**
 * @brief Gets the entire body of the snake.
 * 
 * @return std::vector<Point> containing all segments of the snake.
 */
std::vector<Point> Snake::getBody() const {
    return body_;
}