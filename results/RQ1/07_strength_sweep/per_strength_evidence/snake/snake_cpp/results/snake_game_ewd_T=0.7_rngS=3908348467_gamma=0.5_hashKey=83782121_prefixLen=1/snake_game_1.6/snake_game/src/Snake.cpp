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
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : length_(1) {}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction. The snake
 * moves one cell forward in the direction it is currently facing.
 */
void Snake::move() {
    // Implementation would typically update the snake's position
    // For now, we just ensure the method exists as per the interface
}

/**
 * @brief Increases the length of the snake by one segment.
 * 
 * This method is called when the snake consumes food, causing it to grow
 * by adding a new segment to its body.
 */
void Snake::grow() {
    length_++;
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return int The number of segments in the snake's body.
 */
int Snake::getLength() const {
    return length_;
}