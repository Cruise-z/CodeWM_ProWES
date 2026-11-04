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
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 * The snake starts at position (10, 10) facing right with a length of 3.
 */
Snake::Snake()
    : length_(3),
      x_position_(10),
      y_position_(10),
      direction_(1) {  // Start facing right
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * This method should be called regularly to animate the snake.
 */
void Snake::Move() {
    switch (direction_) {
        case 0:  // Up
            y_position_--;
            break;
        case 1:  // Right
            x_position_++;
            break;
        case 2:  // Down
            y_position_++;
            break;
        case 3:  // Left
            x_position_--;
            break;
        default:
            throw std::invalid_argument("Invalid snake direction");
    }
}

/**
 * @brief Grows the snake by adding a new segment.
 * 
 * Called when the snake consumes food. This increases the snake's length
 * by adding a new segment at the tail.
 */
void Snake::Grow() {
    length_++;
}