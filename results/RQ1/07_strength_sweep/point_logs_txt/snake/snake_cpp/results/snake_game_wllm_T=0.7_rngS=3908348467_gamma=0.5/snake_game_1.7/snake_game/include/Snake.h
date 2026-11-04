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
 * @brief Represents the snake entity in the game.
 * 
 * This class encapsulates the snake's position, direction, and behavior
 * such as movement and growth.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * @param initial_position The starting position of the snake.
     */
    explicit Snake(const std::vector<int>& initial_position);

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's position based on its current direction.
     */
    void Move();

    /**
     * @brief Makes the snake grow by adding a new segment.
     * 
     * The new segment is added at the tail of the snake.
     */
    void Grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return A vector containing the x and y coordinates of the head.
     */
    const std::vector<int>& GetPosition() const;

    /**
     * @brief Sets the direction the snake should move next.
     * 
     * @param direction The new direction for the snake.
     */
    void SetDirection(Direction direction);

    /**
     * @brief Gets the current direction of the snake.
     * 
     * @return The current direction of the snake.
     */
    Direction GetDirection() const;

private:
    // Snake body segments (positions)
    std::vector<std::vector<int>> body_;
    
    // Current direction of movement
    Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_