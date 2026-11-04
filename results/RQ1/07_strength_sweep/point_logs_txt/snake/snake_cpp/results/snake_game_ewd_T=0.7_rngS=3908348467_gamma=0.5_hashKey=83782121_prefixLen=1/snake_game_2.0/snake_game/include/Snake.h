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
 * The Snake class manages the snake's position, movement, and growth mechanics.
 * It provides methods to move the snake in different directions and to grow
 * when it consumes food.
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
     * @brief Increases the snake's length by one segment.
     * 
     * Called when the snake consumes food. This method adds a new segment
     * to the snake's body, effectively increasing its length by one.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return std::pair<int, int> The x and y coordinates of the snake's head.
     */
    std::pair<int, int> get_head_position() const;

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return size_t The number of segments in the snake.
     */
    size_t get_length() const;

    /**
     * @brief Sets the direction the snake will move in the next step.
     * 
     * @param dx Change in x coordinate for the next move
     * @param dy Change in y coordinate for the next move
     */
    void set_direction(int dx, int dy);

private:
    /// @brief The body segments of the snake, stored as (x, y) coordinates
    std::vector<std::pair<int, int>> body_;

    /// @brief The direction the snake is currently moving (dx, dy)
    std::pair<int, int> direction_;

    /// @brief The default initial length of the snake
    static constexpr size_t kDefaultLength = 3;

    /// @brief The default initial x coordinate of the snake's head
    static constexpr int kDefaultHeadX = 5;

    /// @brief The default initial y coordinate of the snake's head
    static constexpr int kDefaultHeadY = 5;
};

#endif // INCLUDE_SNAKE_H_