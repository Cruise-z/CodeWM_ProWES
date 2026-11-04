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
 * Initializes the snake at the default starting position (0, 0).
 */
Snake::Snake() : position_(0, 0), length_(1) {}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the given direction.
 * 
 * @param direction The direction to move the snake
 */
void Snake::Move(Direction direction) {
    switch (direction) {
        case Direction::UP:
            position_.y--;
            break;
        case Direction::DOWN:
            position_.y++;
            break;
        case Direction::LEFT:
            position_.x--;
            break;
        case Direction::RIGHT:
            position_.x++;
            break;
    }
}

/**
 * @brief Grows the snake by one unit.
 * 
 * Increases the snake's length. This is typically called when the snake
 * consumes food.
 */
void Snake::Grow() {
    length_++;
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Point representing the snake's head position
 */
Point Snake::GetPosition() const {
    return position_;
}

/**
 * @brief Sets the snake's position.
 * 
 * @param position The new position for the snake's head
 */
void Snake::SetPosition(const Point& position) {
    position_ = position;
}