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
 * @brief Direction enum for snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * This class handles the snake's position, movement, and growth logic.
 * The snake is represented as a list of coordinates (body segments).
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a default starting position at (0, 0).
     */
    Snake();

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's position by adding a new head segment in the
     * given direction and removing the tail segment.
     * 
     * @param direction The direction to move the snake.
     */
    void Move(Direction direction);

    /**
     * @brief Makes the snake grow by adding a new head segment.
     * 
     * The snake grows when it consumes food. This method adds a new
     * head segment at the current head position.
     */
    void Grow();

    /**
     * @brief Gets the current positions of all body segments.
     * 
     * @return std::vector<std::pair<int, int>> Vector of (x, y) coordinates
     *         representing the snake's body segments.
     */
    const std::vector<std::pair<int, int>>& GetPosition() const;

private:
    // Snake body segments represented as (x, y) coordinates
    std::vector<std::pair<int, int>> body_;
};

#endif  // INCLUDE_SNAKE_H_