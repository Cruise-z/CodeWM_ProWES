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
 * @brief Constructs a new Snake instance at the specified position
 * @param initial_position The starting position of the snake
 */
Snake::Snake(const Position& initial_position)
    : position_(initial_position), direction_(Direction::RIGHT) {}

/**
 * @brief Moves the snake in the specified direction
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    direction_ = direction;
    
    switch (direction_) {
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
 * @brief Grows the snake by adding a new segment at the tail
 */
void Snake::grow() {
    // In a more complete implementation, this would add a new segment
    // For now, we just keep the current implementation
    // The actual growth logic would depend on tracking the snake's body segments
}

/**
 * @brief Gets the current position of the snake's head
 * @return The position of the snake's head
 */
Position Snake::getPosition() const {
    return position_;
}