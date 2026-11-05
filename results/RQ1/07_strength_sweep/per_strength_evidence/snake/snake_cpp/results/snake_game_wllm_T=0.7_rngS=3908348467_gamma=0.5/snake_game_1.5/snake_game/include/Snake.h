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

/**
 * @brief Enumeration of possible directions for snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents the snake in the game.
 * 
 * This class encapsulates the snake's position, direction, and behavior
 * such as movement and growth.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object.
     * 
     * Initializes the snake at the specified starting position.
     * 
     * @param start_position The initial position of the snake's head.
     */
    explicit Snake(const std::vector<int>& start_position);

    /**
     * @brief Move the snake one step in its current direction.
     * 
     * Updates the snake's position based on its current direction.
     * The snake grows if it consumes food in the next position.
     */
    void Move();

    /**
     * @brief Grow the snake by adding a new segment.
     * 
     * This method adds a new segment to the snake's body.
     * Typically called when the snake consumes food.
     */
    void Grow();

    /**
     * @brief Get the current position of the snake's head.
     * 
     * @return std::vector<int> The x,y coordinates of the snake's head.
     */
    const std::vector<int>& GetPosition() const;

    /**
     * @brief Set the direction of the snake's movement.
     * 
     * @param direction The new direction for the snake.
     */
    void SetDirection(Direction direction);

    /**
     * @brief Get the current direction of the snake.
     * 
     * @return Direction The current direction of the snake.
     */
    Direction GetDirection() const;

private:
    // Snake's body segments (head is at index 0)
    std::vector<std::vector<int>> body_;
    
    // Current direction of movement
    Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_