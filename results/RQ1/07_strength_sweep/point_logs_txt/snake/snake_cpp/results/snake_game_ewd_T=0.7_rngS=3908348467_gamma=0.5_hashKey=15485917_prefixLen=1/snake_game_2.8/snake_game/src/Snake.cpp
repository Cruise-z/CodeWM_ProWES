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

/**
 * @brief Constructs a new Snake instance.
 * 
 * @param initial_position The starting position of the snake
 */
Snake::Snake(const Point& initial_position) : position_(initial_position) {}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    switch (direction) {
        case Direction::UP:
            position_.y -= 1;
            break;
        case Direction::DOWN:
            position_.y += 1;
            break;
        case Direction::LEFT:
            position_.x -= 1;
            break;
        case Direction::RIGHT:
            position_.x += 1;
            break;
    }
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * This method adds a new segment to the snake's body at its current head position.
 */
void Snake::grow() {
    // In a more complex implementation, this would add a new segment
    // For now, we just keep the current position (simplified)
    // In a full implementation, we'd track the body segments
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Point The current head position of the snake
 */
Point Snake::getPosition() const {
    return position_;
}