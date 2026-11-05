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

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement logic.
 * It provides methods to move the snake and grow its body when consuming food.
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
     * Updates the snake's position based on its current direction.
     * The snake's body follows the head's movement.
     */
    void move();

    /**
     * @brief Grows the snake by adding a new segment to its body.
     * 
     * Called when the snake consumes food. Adds a new segment to the tail
     * of the snake, effectively increasing its length.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return std::pair<int, int> The x and y coordinates of the snake's head.
     */
    std::pair<int, int> get_head_position() const;

    /**
     * @brief Gets the current positions of all segments of the snake.
     * 
     * @return std::vector<std::pair<int, int>> Vector containing positions of all snake segments.
     */
    std::vector<std::pair<int, int>> get_body_positions() const;

    /**
     * @brief Sets the direction for the snake to move.
     * 
     * @param dx Change in x-coordinate for the next move.
     * @param dy Change in y-coordinate for the next move.
     */
    void set_direction(int dx, int dy);

private:
    // Snake body segments stored as (x, y) coordinates
    std::vector<std::pair<int, int>> body_;
    
    // Current movement direction (delta x, delta y)
    std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_