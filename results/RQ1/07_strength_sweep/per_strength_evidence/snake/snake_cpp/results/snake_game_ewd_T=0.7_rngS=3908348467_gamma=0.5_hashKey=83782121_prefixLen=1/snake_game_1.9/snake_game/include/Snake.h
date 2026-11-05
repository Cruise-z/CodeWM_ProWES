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
 * The Snake class manages the snake's position, movement, and growth behavior.
 * It encapsulates the snake's body segments and provides methods for moving
 * and growing the snake.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance with default initial state.
     * 
     * Creates a snake with an initial position and length. The default
     * initial position is at (5, 5) with a length of 3 segments.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's position by moving it one grid cell in the
     * direction it is currently facing.
     */
    void move();

    /**
     * @brief Increases the length of the snake by one segment.
     * 
     * Adds a new segment to the end of the snake's body. This method is
     * typically called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * Returns the coordinates of the snake's head segment.
     * 
     * @return std::pair<int, int> The x and y coordinates of the head
     */
    std::pair<int, int> get_head_position() const;

    /**
     * @brief Gets the current length of the snake.
     * 
     * Returns the number of segments that make up the snake's body.
     * 
     * @return size_t The length of the snake
     */
    size_t get_length() const;

private:
    /// @brief The body segments of the snake, stored as (x, y) coordinates
    std::vector<std::pair<int, int>> body_;

    /// @brief The current direction of the snake's movement
    enum class Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    };
    
    /// @brief Current direction of the snake
    Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_