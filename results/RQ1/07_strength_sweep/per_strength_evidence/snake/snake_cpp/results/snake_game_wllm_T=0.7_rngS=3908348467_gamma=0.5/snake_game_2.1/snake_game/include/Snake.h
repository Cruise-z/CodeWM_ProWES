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
     * @brief Makes the snake grow by adding a new segment.
     * 
     * Adds a new segment to the end of the snake's body.
     * This is typically called when the snake consumes food.
     */
    void Grow();

    /**
     * @brief Gets the current positions of all snake segments.
     * 
     * Returns a vector of coordinate pairs representing the positions
     * of each segment of the snake's body.
     * 
     * @return const std::vector<std::pair<int, int>>& Vector of snake segment positions.
     */
    const std::vector<std::pair<int, int>>& GetPosition() const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * Determines whether the snake's head has intersected with any part
     * of its own body.
     * 
     * @return bool True if collision detected, false otherwise.
     */
    bool HasCollision() const;

private:
    // Snake body segments represented as (x, y) coordinates
    std::vector<std::pair<int, int>> body_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_