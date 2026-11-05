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
 * @brief Direction of snake movement
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents the snake entity in the Snake game.
 * 
 * This class manages the snake's position, length, and movement logic.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * @param initial_position The starting position of the snake (x, y)
     */
    explicit Snake(std::pair<int, int> initial_position);

    /**
     * @brief Moves the snake one step in the current direction.
     * 
     * Updates the snake's head position based on its current direction.
     * The body follows the head.
     */
    void move();

    /**
     * @brief Makes the snake grow by one segment.
     * 
     * Increases the snake's length by adding a new segment at the tail.
     */
    void grow();

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return int The number of segments in the snake
     */
    int get_length() const;

    /**
     * @brief Gets the current head position of the snake.
     * 
     * @return std::pair<int, int> The x, y coordinates of the snake's head
     */
    std::pair<int, int> get_head_position() const;

    /**
     * @brief Gets all positions of the snake's body segments.
     * 
     * @return std::vector<std::pair<int, int>> Vector containing all body segment positions
     */
    std::vector<std::pair<int, int>> get_body_positions() const;

    /**
     * @brief Sets the direction of the snake's movement.
     * 
     * @param direction The new direction for the snake
     */
    void set_direction(Direction direction);

    /**
     * @brief Gets the current direction of the snake.
     * 
     * @return Direction The current movement direction of the snake
     */
    Direction get_direction() const;

 private:
    std::vector<std::pair<int, int>> body_;  ///< Stores positions of all body segments
    Direction direction_;                   ///< Current movement direction of the snake
};

#endif  // INCLUDE_SNAKE_H_