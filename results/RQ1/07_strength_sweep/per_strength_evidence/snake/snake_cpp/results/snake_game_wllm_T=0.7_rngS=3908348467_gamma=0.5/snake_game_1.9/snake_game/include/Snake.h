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
#include <cstdint>

/**
 * @brief Enumeration of possible movement directions for the snake.
 */
enum class Direction : std::int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * This class encapsulates the snake's position, direction, and behavior
 * including movement and growth mechanics.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake at the specified starting position.
     * 
     * @param start_position The initial position of the snake's head.
     */
    explicit Snake(const std::vector<std::int32_t>& start_position);

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's position based on its current direction.
     * The snake's body follows the head's movement.
     */
    void Move();

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     * 
     * This method is typically called when the snake consumes food.
     */
    void Grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return A vector containing the x and y coordinates of the head.
     */
    const std::vector<std::int32_t>& GetPosition() const;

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

    /**
     * @brief Gets the length of the snake.
     * 
     * @return The number of segments in the snake.
     */
    std::size_t GetLength() const;

private:
    /** @brief The current position of the snake's head */
    std::vector<std::int32_t> position_;

    /** @brief The direction the snake is currently moving */
    Direction direction_;

    /** @brief The body segments of the snake */
    std::vector<std::vector<std::int32_t>> body_;
};

#endif  // INCLUDE_SNAKE_H_