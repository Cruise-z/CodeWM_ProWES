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
 * The Snake class manages the snake's position, growth, and movement within
 * the game grid. It provides methods for moving the snake and growing its body
 * when food is consumed.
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
     * Updates the snake's position by moving its head one grid cell forward
     * in the current direction. The body follows the head's movement.
     */
    void move();

    /**
     * @brief Grows the snake by adding a new segment to its body.
     * 
     * Increases the snake's length by one segment. This method is typically
     * called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return std::pair<int, int> The row and column coordinates of the snake's head.
     */
    std::pair<int, int> get_head_position() const;

    /**
     * @brief Gets the current positions of all segments of the snake.
     * 
     * @return std::vector<std::pair<int, int>> Vector containing row and column
     *         coordinates of each segment of the snake's body.
     */
    std::vector<std::pair<int, int>> get_body_positions() const;

private:
    /** @brief The current position of the snake's head */
    std::pair<int, int> head_position_;
    
    /** @brief The positions of all segments of the snake's body */
    std::vector<std::pair<int, int>> body_positions_;
    
    /** @brief The current direction of snake movement */
    enum class Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    };
    
    /** @brief The current direction of the snake */
    Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_