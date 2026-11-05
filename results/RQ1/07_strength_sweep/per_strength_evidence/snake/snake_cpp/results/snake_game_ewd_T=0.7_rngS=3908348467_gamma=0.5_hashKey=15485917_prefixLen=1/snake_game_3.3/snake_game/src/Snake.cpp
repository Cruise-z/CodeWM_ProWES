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
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance at the specified position
 * 
 * @param initial_position The starting position of the snake
 */
Snake::Snake(const Position& initial_position)
    : head_position_(initial_position),
      current_direction_(Direction::RIGHT) {
}

/**
 * @brief Moves the snake in the specified direction
 * 
 * Updates the snake's head position based on the current direction.
 * The body follows the head automatically.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    // Store the current direction
    current_direction_ = direction;
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head_position_.y -= 1;
            break;
        case Direction::DOWN:
            head_position_.y += 1;
            break;
        case Direction::LEFT:
            head_position_.x -= 1;
            break;
        case Direction::RIGHT:
            head_position_.x += 1;
            break;
    }
}

/**
 * @brief Makes the snake grow by adding a new segment
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::grow() {
    // In a more complete implementation, this would add a new segment
    // For now, we just ensure the snake maintains its current state
    // In a real game, we'd track the body segments and add a new one
}

/**
 * @brief Gets the current position of the snake's head
 * 
 * @return Position of the snake's head
 */
Position Snake::getPosition() const {
    return head_position_;
}