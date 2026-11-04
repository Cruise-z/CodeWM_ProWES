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
 * Initializes the snake with a starting position.
 * 
 * @param initial_position The initial position of the snake's head.
 */
Snake::Snake(const Point& initial_position)
    : segments_({initial_position}),
      current_direction_(Direction::RIGHT) {
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the given direction.
 * 
 * @param direction The direction to move the snake.
 */
void Snake::Move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Get the current head position
    Point head = segments_.front();
    
    // Calculate the new head position based on the direction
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
    
    // Insert the new head position at the beginning of the segments vector
    segments_.insert(segments_.begin(), head);
}

/**
 * @brief Grows the snake by adding a new segment.
 * 
 * Adds a new segment to the end of the snake, effectively increasing
 * its length.
 */
void Snake::Grow() {
    // Get the tail position (last segment)
    Point tail = segments_.back();
    
    // Add a new segment at the tail position
    segments_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The current position of the snake's head.
 */
Point Snake::GetPosition() const {
    if (segments_.empty()) {
        return Point(0, 0);
    }
    return segments_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake.
 */
size_t Snake::GetLength() const {
    return segments_.size();
}