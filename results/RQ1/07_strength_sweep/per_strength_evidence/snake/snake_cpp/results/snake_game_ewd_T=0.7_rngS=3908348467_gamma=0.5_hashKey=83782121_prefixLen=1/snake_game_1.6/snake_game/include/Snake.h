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

#ifndef INCLUDE_SNAKE_H_
#define INCLUDE_SNAKE_H_

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement within
 * the game world. It provides methods for moving the snake and growing its body.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's position based on its current direction. The snake
     * moves one cell forward in the direction it is currently facing.
     */
    void move();

    /**
     * @brief Increases the length of the snake by one segment.
     * 
     * This method is called when the snake consumes food, causing it to grow
     * by adding a new segment to its body.
     */
    void grow();

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return int The number of segments in the snake's body.
     */
    int getLength() const;

private:
    int length_;  ///< The current length of the snake
};

#endif  // INCLUDE_SNAKE_H_