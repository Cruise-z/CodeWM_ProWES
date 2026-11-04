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
 * @brief Represents the snake in the game
 * 
 * This class handles the snake's position, movement, and growth logic.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object
     * 
     * Initializes the snake with a default position at the center of the map
     */
    Snake();

    /**
     * @brief Move the snake in the specified direction
     * 
     * Updates the snake's position by moving one step in the given direction.
     * The snake grows when it consumes food.
     * 
     * @param direction The direction to move ('U', 'D', 'L', 'R')
     */
    void move(char direction);

    /**
     * @brief Grow the snake by adding a new segment
     * 
     * Adds a new segment to the end of the snake.
     */
    void grow();

    /**
     * @brief Get the current position of the snake
     * 
     * @return const std::vector<std::pair<int, int>>& The vector of positions representing the snake
     */
    const std::vector<std::pair<int, int>>& get_position() const;

    /**
     * @brief Set the snake's position
     * 
     * @param position The new position to set
     */
    void set_position(const std::vector<std::pair<int, int>>& position);

    /**
     * @brief Get the head position of the snake
     * 
     * @return std::pair<int, int> The position of the snake's head
     */
    std::pair<int, int> get_head_position() const;

private:
    // Snake body segments represented as (row, column) pairs
    std::vector<std::pair<int, int>> position_;
};

#endif  // INCLUDE_SNAKE_H_